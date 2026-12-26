import java.math.BigDecimal;

public class PaymentProcessorTest {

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
        PaymentProcessor pp = new PaymentProcessor();
        PaymentProcessor.Payment p1 = new PaymentProcessor.Payment(
                "pay-1", "A1", "EUR", new BigDecimal("100.00"), PaymentProcessor.Status.SUCCESS);
        PaymentProcessor.Payment p2 = new PaymentProcessor.Payment(
                "pay-2", "A1", "EUR", new BigDecimal("40.00"), PaymentProcessor.Status.SUCCESS);
        PaymentProcessor.Payment p3 = new PaymentProcessor.Payment(
                "pay-3", "A2", "PLN", new BigDecimal("200.00"), PaymentProcessor.Status.FAILED);

        check("first delivery processed", true, pp.process(p1));
        check("second payment processed", true, pp.process(p2));
        check("failed payment processed", true, pp.process(p3));
        // Kafka redelivers pay-1. It must not count twice.
        check("duplicate delivery rejected", false, pp.process(p1));
        check("processed count stays 3", 3, pp.processedCount());
        check("EUR total", new BigDecimal("140.00"), pp.totalsByCurrency().get("EUR"));
        check("PLN has no successful total", null, pp.totalsByCurrency().get("PLN"));

        System.out.println(passed + " passed, " + failed + " failed");
    }
}
