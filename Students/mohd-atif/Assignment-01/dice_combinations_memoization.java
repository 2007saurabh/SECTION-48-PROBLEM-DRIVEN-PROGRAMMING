import java.util.*;
public class dice_combinations_memoization {
    static final int MOD = 1000000007;
    static long[] dp;
    static long solve(int n) {
        if (n == 0) return 1;
        if (dp[n] != -1) return dp[n];
        long ans = 0;
        for (int i = 1; i <= 6 && i <= n; i++) {
            ans = (ans + solve(n - i)) % MOD;
        }
        return dp[n] = ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dp = new long[n + 1];
        Arrays.fill(dp, -1);
        System.out.println(solve(n));
    }
}