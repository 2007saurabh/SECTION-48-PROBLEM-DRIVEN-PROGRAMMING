import java.util.Scanner;

public class dice_combinations_greedy {
    static final int MOD = 1000000007;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            long sum = 0;
            for (int die = 1; die <= 6 && die <= i; die++) {
                sum = (sum + dp[i - die]) % MOD;
            }
            dp[i] = (int) sum;
        }
        System.out.println(dp[n]);
        sc.close();
    }
}