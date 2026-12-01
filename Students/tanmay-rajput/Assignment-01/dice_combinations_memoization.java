import java.util.*;

// Top-down version: cache keyed by remaining sum, stored in a HashMap.
class dice_combinations_memoization {
    private static final long MODULO = 1_000_000_007L;
    private static final Map<Integer, Long> cache = new HashMap<>();

    private static long ways(int remaining) {
        if (remaining == 0) return 1L;
        Long hit = cache.get(remaining);
        if (hit != null) return hit;

        long sum = 0;
        int face = 1;
        while (face <= 6 && face <= remaining) {
            sum += ways(remaining - face);
            face++;
        }
        sum %= MODULO;
        cache.put(remaining, sum);
        return sum;
    }

    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        // fill bottom-up first so recursion depth stays small for large n
        for (int i = 1; i <= n; i++) {
            ways(i);
        }
        System.out.println(ways(n));
    }
}
