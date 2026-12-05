import java.util.Scanner;

public class DiceCombinationsTabulation {
    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int sum = 1; sum <= n; sum++) {
            long ways = 0;
            for (int face = 1; face <= 6; face++) {
                if (sum - face >= 0) {
                    ways = (ways + dp[sum - face]) % MOD;
                }
            }
            dp[sum] = (int) ways;
        }

        System.out.println(dp[n]);
    }
}
