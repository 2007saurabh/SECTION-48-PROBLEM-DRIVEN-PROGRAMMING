import java.util.*;

public class dice_combinations_memoization {
    static int mod = 1000000007;
    static int[] dp;

    static int fun(int n) {
        if (n == 0)
            return 1;
        if (n < 0)
            return 0;
        if (dp[n] != -1)
            return dp[n];

        long ways = 0;
        for (int i = 1; i <= 6; i++) {
            ways = (ways + fun(n - i)) % mod;
        }
        return dp[n] = (int) ways;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fun(n));
    }
}