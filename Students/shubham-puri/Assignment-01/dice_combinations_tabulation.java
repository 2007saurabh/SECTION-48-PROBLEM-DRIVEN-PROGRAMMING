import java.util.Scanner;

public class dice_combinations_tabulation {
    static final long MOD = 1_000_000_007L;
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long[] dp = new long[n + 1];
        dp[0] = 1;

        for(int i = 1; i <= n; i++) {
            for(int d = 1; d <= 6; d++) {
                if(i - d >= 0) {
                    dp[i] = (dp[i] + dp[i - d]) % MOD;
                }
            }
        }
        System.out.println(dp[n]);
    }
}