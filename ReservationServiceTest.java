import java.util.List;

public class ReservationServiceTest {
    static int pass = 0, fail = 0;
    static void check(String name, Object actual, Object expected) {
        if (expected.equals(actual)) { pass++; System.out.println("PASS " + name); }
        else { fail++; System.out.println("FAIL " + name + " expected=" + expected + " actual=" + actual); }
    }
    public static void main(String[] args) {
        ReservationService s = new ReservationService();
        s.addRoom("A", 4);
        s.addRoom("B", 2);
        check("book ok", s.book("r1", "A", 9, 11, 3), true);
        check("overlap rejected", s.book("r2", "A", 10, 12, 2), false);
        check("adjacent ok", s.book("r3", "A", 11, 12, 4), true);
        check("over capacity rejected", s.book("r4", "B", 9, 10, 3), false);
        check("zero people rejected", s.book("r5", "B", 9, 10, 0), false);
        check("hour out of range rejected", s.book("r6", "B", 23, 25, 1), false);
        check("cancel ok", s.cancel("r1"), true);
        check("cancelled slot rebookable", s.book("r7", "A", 9, 11, 2), true);
        check("bookedHours excludes cancelled", s.bookedHours("A"), 3);
        check("activeOverlapping sorted", s.activeOverlapping("A", 10, 12), List.of("r7", "r3"));
        check("activeOverlapping empty", s.activeOverlapping("B", 0, 24), List.of());
        System.out.println(pass + " pass, " + fail + " fail");
    }
}
