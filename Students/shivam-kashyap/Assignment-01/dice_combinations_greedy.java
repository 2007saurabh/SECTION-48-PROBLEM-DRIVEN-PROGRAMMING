import java.util.*;

class Main {
    static long[] dp;
    static long mod = 1000000007;

    static long countWays(int n) {
        if (n == 0) {
            return 1;
        }

        if (n < 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        long ways = 0;

        for (int i = 1; i <= 6; i++) {
            ways = (ways + countWays(n - i)) % mod;
        }

        dp[n] = ways;
        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new long[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(countWays(n));

        sc.close();
    }
}