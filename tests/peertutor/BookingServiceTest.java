package peertutor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookingServiceTest {
    private static final LocalDateTime START = LocalDateTime.of(2027, 1, 18, 16, 0);
    private static final LocalDateTime DAY_BEFORE = START.minusDays(1);

    private CreditLedger ledger;
    private BookingService service;
    private Slot slot;

    @BeforeEach
    void setUp() {
        ledger = new CreditLedger();
        service = new BookingService(ledger, 10);
        slot = new Slot("asha", "BCSE301", START, START.plusHours(1), 1);
        ledger.add("ravi", 20, "Welcome credits", DAY_BEFORE);
    }

    @Test
    void bookingTakesAPlaceAndCredits() {
        service.book("ravi", slot, DAY_BEFORE);
        assertEquals(0, service.placesLeft(slot));
        assertEquals(10, ledger.balance("ravi"));
        assertEquals(2, ledger.history("ravi").size());
    }

    @Test
    void refusesALearnerWithoutEnoughCredits() {
        ledger.add("meera", 5, "Welcome credits", DAY_BEFORE);
        assertThrows(IllegalStateException.class, () -> service.book("meera", slot, DAY_BEFORE));
        assertEquals(5, ledger.balance("meera"));
        assertEquals(1, service.placesLeft(slot));
    }

    @Test
    void refusesTheSameLearnerTwice() {
        Slot group = new Slot("asha", "BCSE301", START, START.plusHours(1), 3);
        service.book("ravi", group, DAY_BEFORE);
        assertThrows(IllegalStateException.class, () -> service.book("ravi", group, DAY_BEFORE));
        assertEquals(10, ledger.balance("ravi"));
    }

    @Test
    void earlyCancellationRefundsEverything() {
        service.book("ravi", slot, DAY_BEFORE);
        assertEquals(10, service.cancel("ravi", slot, START.minusHours(13)));
        assertEquals(20, ledger.balance("ravi"));
        assertEquals(1, service.placesLeft(slot));
    }

    @Test
    void lateCancellationRefundsHalf() {
        service.book("ravi", slot, DAY_BEFORE);
        assertEquals(5, service.cancel("ravi", slot, START.minusHours(12)));
        assertEquals(15, ledger.balance("ravi"));
    }

    @Test
    void onlyOneLearnerGetsTheLastPlace() throws Exception {
        int count = 20;
        for (int i = 0; i < count; i++) {
            ledger.add("learner" + i, 10, "Welcome credits", DAY_BEFORE);
        }
        ExecutorService pool = Executors.newFixedThreadPool(count);
        CountDownLatch go = new CountDownLatch(1);
        List<Future<Boolean>> results = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String learner = "learner" + i;
            results.add(pool.submit(() -> {
                go.await();
                try {
                    service.book(learner, slot, DAY_BEFORE);
                    return true;
                } catch (IllegalStateException full) {
                    return false;
                }
            }));
        }
        go.countDown();
        int booked = 0;
        for (Future<Boolean> result : results) {
            if (result.get()) {
                booked++;
            }
        }
        pool.shutdown();
        assertEquals(1, booked);
        assertEquals(0, service.placesLeft(slot));
    }
}
