package peertutor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class TutorScheduleTest {
    private static final LocalDateTime FOUR_PM = LocalDateTime.of(2027, 1, 18, 16, 0);

    private static Slot slot(LocalDateTime start) {
        return new Slot("asha", "BCSE301", start, start.plusHours(1), 1);
    }

    @Test
    void rejectsAnOverlappingSlot() {
        TutorSchedule schedule = new TutorSchedule("asha");
        schedule.publish(slot(FOUR_PM));
        assertThrows(IllegalStateException.class, () -> schedule.publish(slot(FOUR_PM.plusMinutes(30))));
        assertEquals(1, schedule.slots().size());
    }

    @Test
    void allowsBackToBackSlots() {
        TutorSchedule schedule = new TutorSchedule("asha");
        schedule.publish(slot(FOUR_PM));
        schedule.publish(slot(FOUR_PM.plusHours(1)));
        assertEquals(2, schedule.slots().size());
    }

    @Test
    void rejectsASlotThatEndsBeforeItStarts() {
        assertThrows(IllegalArgumentException.class,
                () -> new Slot("asha", "BCSE301", FOUR_PM, FOUR_PM.minusHours(1), 1));
    }
}
