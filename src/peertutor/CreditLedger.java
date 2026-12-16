package peertutor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Every credit and debit, in order (US-12).
 * The balance is never stored. It is always the sum of the entries.
 */
public class CreditLedger {

    public record Entry(String student, int amount, String reason, LocalDateTime time) { }

    private final List<Entry> entries = new ArrayList<>();

    public synchronized void add(String student, int amount, String reason, LocalDateTime time) {
        if (amount == 0) {
            throw new IllegalArgumentException("An entry cannot be zero");
        }
        entries.add(new Entry(student, amount, reason, time));
    }

    public synchronized int balance(String student) {
        int total = 0;
        for (Entry entry : entries) {
            if (entry.student().equals(student)) {
                total += entry.amount();
            }
        }
        return total;
    }

    public synchronized List<Entry> history(String student) {
        return entries.stream().filter(entry -> entry.student().equals(student)).toList();
    }
}
