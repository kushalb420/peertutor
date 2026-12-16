package peertutor;

import java.util.ArrayList;
import java.util.List;

/** The slots published by one tutor (US-04). */
public class TutorSchedule {
    private final String tutor;
    private final List<Slot> slots = new ArrayList<>();

    public TutorSchedule(String tutor) {
        this.tutor = tutor;
    }

    public void publish(Slot slot) {
        if (!slot.tutor().equals(tutor)) {
            throw new IllegalArgumentException("This slot belongs to another tutor");
        }
        for (Slot existing : slots) {
            if (existing.overlaps(slot)) {
                throw new IllegalStateException("This slot overlaps one you already published");
            }
        }
        slots.add(slot);
    }

    public List<Slot> slots() {
        return List.copyOf(slots);
    }
}
