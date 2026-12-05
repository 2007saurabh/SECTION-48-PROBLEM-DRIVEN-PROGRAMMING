import java.util.Scanner;

public class dice_combinations_greedy {
    static final int MOD = 1000000007;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            long sum = 0;
            for (int dice = 1; dice <= 6 && dice <= i; dice++) {
                sum = (sum + dp[i - dice]) % MOD;
            }
            dp[i] = (int) sum;
        }
        System.out.println(dp[n]);
        scanner.close();
    }
}
