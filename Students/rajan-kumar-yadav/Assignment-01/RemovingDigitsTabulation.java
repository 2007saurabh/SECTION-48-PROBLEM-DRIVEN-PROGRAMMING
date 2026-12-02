import java.util.Scanner;
public class RemovingDigitsTabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;

            int x = i;
            while (x > 0) {
                int digit = x % 10;
                if (digit != 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - digit]);
                }
                x /= 10;
            }
        }
        System.out.println(dp[n]);
    }
}
