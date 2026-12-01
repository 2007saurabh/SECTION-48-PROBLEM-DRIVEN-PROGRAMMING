import java.util.*;

// Counts ordered dice sequences summing to n using a sliding window of the last six results.
class dice_combinations_greedy {
    private static final int MODULO = 1_000_000_007;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int target = in.nextInt();

        long[] window = new long[6];
        window[0] = 1; // ways to reach sum 0
        long current = 1;

        for (int sum = 1; sum <= target; sum++) {
            long total = 0;
            for (long w : window) {
                total += w;
            }
            current = total % MODULO;
            // shift window by one slot
            for (int k = 5; k > 0; k--) {
                window[k] = window[k - 1];
            }
            window[0] = current;
        }

        System.out.println(target == 0 ? 1 : current);
    }
}
