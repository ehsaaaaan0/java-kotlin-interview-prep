import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentProcessor {

    public enum Status { SUCCESS, FAILED }

    public record Payment(String paymentId, String accountId, String currency,
                          BigDecimal amount, Status status) {}

    private final List<Payment> processed = new ArrayList<>();

    // Process a payment. The same paymentId must never be processed twice:
    // a duplicate delivery returns false and changes nothing.
    // Returns true when this call processed it.
    public boolean process(Payment p) {
        processed.add(p);
        return true;
    }

    public int processedCount() {
        return processed.size();
    }

    // Total successful amount per currency.
    public Map<String, BigDecimal> totalsByCurrency() {
        Map<String, BigDecimal> result = new HashMap<>();
        for (Payment p : processed) {
            if (p.status() == Status.SUCCESS) {
                result.put(p.currency(), p.amount());
            }
        }
        return result;
    }

    // Part 3, write it yourself: successful payments for one account,
    // largest amount first. Ties keep the order they were processed in.
    // public List<Payment> successfulForAccount(String accountId)
}
