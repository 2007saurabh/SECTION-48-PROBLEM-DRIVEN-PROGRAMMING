import java.util.*;

class dice_combinations_tabulation {
    static long mod = 1000000007;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long[] dp = new long[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 6; j++) {
                if (i >= j) {
                    dp[i] = (dp[i] + dp[i - j]) % mod;
                }
            }
        }

        System.out.println(dp[n]);
    }
}
