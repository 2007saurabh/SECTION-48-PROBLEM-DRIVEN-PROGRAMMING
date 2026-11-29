import java.util.*;
public class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int temp = i; temp > 0; temp /= 10) {
                int digit = temp % 10;
                if (digit != 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - digit]);
                }
            }
        }
        System.out.println(dp[n]);
    }
}