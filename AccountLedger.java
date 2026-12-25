import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AccountLedger {

    public enum Type { DEPOSIT, WITHDRAWAL }

    public record Transaction(String accountId, Type type, BigDecimal amount, LocalDateTime time) {}

    private final List<Transaction> transactions = new ArrayList<>();

    public void add(Transaction t) {
        transactions.add(t);
    }

    // Balance per account: deposits add, withdrawals subtract.
    public Map<String, BigDecimal> balances() {
        Map<String, BigDecimal> result = new HashMap<>();
        for (Transaction t : transactions) {
            BigDecimal current = result.getOrDefault(t.accountId(), BigDecimal.ZERO);
            if (t.type() == Type.DEPOSIT) {
                result.put(t.accountId(), current.add(t.amount()));
            } else {
                result.put(t.accountId(), current.add(t.amount()));
            }
        }
        return result;
    }

    // Average transaction amount for one account. Zero if the account has none.
    public BigDecimal averageAmount(String accountId) {
        BigDecimal sum = BigDecimal.ZERO;
        int count = 0;
        for (Transaction t : transactions) {
            if (t.accountId().equals(accountId)) {
                sum = sum.add(t.amount());
                count++;
            }
        }
        if (count == 0) {
            return BigDecimal.ZERO;
        }
        return sum.divide(BigDecimal.valueOf(count));
    }

    // Part 3, write it yourself: total withdrawn per account between two times, inclusive.
    // public Map<String, BigDecimal> withdrawnBetween(LocalDateTime from, LocalDateTime to)
}
