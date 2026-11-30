import java.util.*;

// Bottom-up: dp[i] gathers contributions pushed forward from earlier sums.
class dice_combinations_tabulation {
    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int[] ways = new int[n + 7];
        ways[0] = 1;

        for (int from = 0; from < n; from++) {
            if (ways[from] == 0) continue;
            for (int roll = 1; roll <= 6; roll++) {
                int to = from + roll;
                ways[to] = (ways[to] + ways[from]) % MOD;
            }
        }
        System.out.println(ways[n]);
    }
}
