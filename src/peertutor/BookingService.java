package peertutor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Booking and cancelling a place in a slot (US-06 and US-07).
 * The methods are synchronized so that two learners cannot both take the last place.
 * A database transaction will replace this once the schema from Exp 3 is ready.
 */
public class BookingService {
    private static final Duration FULL_REFUND_WINDOW = Duration.ofHours(12);

    private final CreditLedger ledger;
    private final int cost;
    private final Map<Slot, Set<String>> learners = new HashMap<>();

    public BookingService(CreditLedger ledger, int cost) {
        if (cost < 1) {
            throw new IllegalArgumentException("A session must cost at least one credit");
        }
        this.ledger = ledger;
        this.cost = cost;
    }

    public synchronized void book(String learner, Slot slot, LocalDateTime now) {
        Set<String> booked = learners.computeIfAbsent(slot, s -> new LinkedHashSet<>());
        if (!now.isBefore(slot.start())) {
            throw new IllegalStateException("This session has already started");
        }
        if (learner.equals(slot.tutor())) {
            throw new IllegalStateException("A tutor cannot book their own slot");
        }
        if (booked.contains(learner)) {
            throw new IllegalStateException("You have already booked this slot");
        }
        if (booked.size() >= slot.capacity()) {
            throw new IllegalStateException("This slot is full");
        }
        if (ledger.balance(learner) < cost) {
            throw new IllegalStateException("You do not have enough credits");
        }
        ledger.add(learner, -cost, "Booked " + slot.course(), now);
        booked.add(learner);
    }

    /** Returns the number of credits refunded: all of them, or half if it is late. */
    public synchronized int cancel(String learner, Slot slot, LocalDateTime now) {
        Set<String> booked = learners.getOrDefault(slot, Set.of());
        if (!booked.contains(learner)) {
            throw new IllegalStateException("There is no booking to cancel");
        }
        if (!now.isBefore(slot.start())) {
            throw new IllegalStateException("This session has already started");
        }
        boolean early = Duration.between(now, slot.start()).compareTo(FULL_REFUND_WINDOW) > 0;
        int refund = early ? cost : cost / 2;
        booked.remove(learner);
        if (refund > 0) {
            ledger.add(learner, refund, "Cancelled " + slot.course(), now);
        }
        return refund;
    }

    public synchronized int placesLeft(Slot slot) {
        return slot.capacity() - learners.getOrDefault(slot, Set.of()).size();
    }
}
