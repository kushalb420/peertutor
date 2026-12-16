package peertutor;

import java.time.LocalDateTime;

/** A time that a tutor is free to teach (US-04). */
public record Slot(String tutor, String course, LocalDateTime start, LocalDateTime end, int capacity) {

    public Slot {
        if (!start.isBefore(end)) {
            throw new IllegalArgumentException("A slot must start before it ends");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("A slot needs at least one place");
        }
    }

    /** Slots that only touch, such as 4-5 pm and 5-6 pm, do not overlap. */
    public boolean overlaps(Slot other) {
        return start.isBefore(other.end) && other.start.isBefore(end);
    }
}
