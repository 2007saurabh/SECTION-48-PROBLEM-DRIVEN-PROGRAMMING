import java.util.Arrays;
import java.util.Scanner;

public class DiceCombinationsMemoization {
    private static final int MOD = 1_000_000_007;
    private static int[] memo;

    private static int solve(int sum) {
        if (sum == 0) return 1;
        if (sum < 0) return 0;
        if (memo[sum] != -1) return memo[sum];

        long ways = 0;
        for (int face = 1; face <= 6; face++) {
            ways = (ways + solve(sum - face)) % MOD;
        }
        return memo[sum] = (int) ways;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(solve(n));
    }
}
