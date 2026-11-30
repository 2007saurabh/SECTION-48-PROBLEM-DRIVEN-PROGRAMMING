import java.util.*;
public class removing_digits_memoization {
    static int[] dp;
    static int solve(int n) {
        if (n == 0) return 0;
        if (dp[n] != -1) return dp[n];
        int ans = Integer.MAX_VALUE;
        for (int temp = n; temp > 0; temp /= 10) {
            int digit = temp % 10;
            if (digit != 0) {
                ans = Math.min(ans, 1 + solve(n - digit));
            }
        }
        return dp[n] = ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        dp = new int[n + 1];
        Arrays.fill(dp, -1);
        System.out.println(solve(n));
    }
}