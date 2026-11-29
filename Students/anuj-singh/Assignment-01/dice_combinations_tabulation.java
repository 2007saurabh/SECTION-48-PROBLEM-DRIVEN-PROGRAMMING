import java.util.Scanner;

public class dice_combinations_tabulation {
    public static void main(String[] args) {
        final int MOD = 1000000007;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        dp[0] = 1;

        for (int s = 1; s <= n; s++) {
            for (int die = 1; die <= 6 && die <= s; die++) {
                dp[s] = (dp[s] + dp[s - die]) % MOD;
            }
        }

        System.out.println(dp[n]);
    }
}
