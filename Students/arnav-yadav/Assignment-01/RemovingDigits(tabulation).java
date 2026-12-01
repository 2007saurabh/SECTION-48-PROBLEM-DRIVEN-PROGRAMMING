import java.util.*;

public class dice_combinations_tabulation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int mod = 1000000007;

        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            long ways = 0;

            for (int j = 1; j <= 6; j++) {
                if (i - j >= 0)
                    ways = (ways + dp[i - j]) % mod;
            }

            dp[i] = (int) ways;
        }

        System.out.print(dp[n]);

    }

}