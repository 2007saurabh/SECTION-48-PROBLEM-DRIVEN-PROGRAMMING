import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1000000000);
        dp[0] = 0;

        for (int x = 1; x <= n; x++) {
            for (int t = x; t > 0; t /= 10) {
                int d = t % 10;
                if (d != 0) dp[x] = Math.min(dp[x], dp[x - d] + 1);
            }
        }

        System.out.println(dp[n]);
    }
}
