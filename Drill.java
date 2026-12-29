public class Drill {
    static long highestBalance(long[][] events) {
        java.util.Arrays.sort(events, java.util.Comparator.comparingLong(a -> a[0]));
        long bal = 0, max = 0;
        int i = 0;
        while (i < events.length) {
            long t = events[i][0];
            while (i < events.length && events[i][0] == t) {
                bal += events[i][1];
                i++;
            }
            max = Math.max(max, bal);
        }
        return max;
    }

    public static void main(String[] args) {
        check(100, new long[][]{{3, -50}, {1, 100}, {2, -30}});
        check(70, new long[][]{{1, 50}, {1, -80}, {2, 100}});
        check(0, new long[][]{});
        check(0, new long[][]{{5, -10}});
        check(30, new long[][]{{2, 30}, {2, -10}, {1, 10}});
        System.out.println("all tests pass");
    }

    static void check(long e, long[][] ev) {
        long g = highestBalance(ev);
        if (g != e) throw new AssertionError("expected " + e + " got " + g);
    }
}
