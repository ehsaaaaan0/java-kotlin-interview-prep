import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountLedgerTest {

    static int passed = 0;
    static int failed = 0;

    static void check(String name, Object expected, Object actual) {
        boolean ok;
        if (expected instanceof BigDecimal e && actual instanceof BigDecimal a) {
            ok = e.compareTo(a) == 0;
        } else {
            ok = java.util.Objects.equals(expected, actual);
        }
        if (ok) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + " expected=" + expected + " actual=" + actual);
        }
    }

    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.of(2026, 12, 25, 10, 0);
        AccountLedger ledger = new AccountLedger();
        ledger.add(new AccountLedger.Transaction("A1", AccountLedger.Type.DEPOSIT, new BigDecimal("100.00"), now));
        ledger.add(new AccountLedger.Transaction("A1", AccountLedger.Type.WITHDRAWAL, new BigDecimal("30.00"), now.plusHours(1)));
        ledger.add(new AccountLedger.Transaction("A2", AccountLedger.Type.DEPOSIT, new BigDecimal("50.00"), now));
        ledger.add(new AccountLedger.Transaction("A1", AccountLedger.Type.DEPOSIT, new BigDecimal("10.00"), now.plusHours(2)));

        check("A1 balance", new BigDecimal("80.00"), ledger.balances().get("A1"));
        check("A2 balance", new BigDecimal("50.00"), ledger.balances().get("A2"));
        check("A1 average", new BigDecimal("46.67"), ledger.averageAmount("A1"));
        check("unknown account average", BigDecimal.ZERO, ledger.averageAmount("ZZ"));
        check("empty ledger balances", 0, new AccountLedger().balances().size());

        System.out.println(passed + " passed, " + failed + " failed");
    }
}
