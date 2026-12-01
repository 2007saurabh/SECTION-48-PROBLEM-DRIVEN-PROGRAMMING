import java.util.Scanner;

public class dice_combinations_tabulation {

    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int target = input.nextInt();
        int[] dp = new int[target + 1];

        // There is one way to make sum 0: choose no dice.
        dp[0] = 1;

        for (int sum = 1; sum <= target; sum++) {
            long ways = 0;

            for (int dice = 1; dice <= 6 && dice <= sum; dice++) {
                ways += dp[sum - dice];
                ways %= MOD;
            }

            dp[sum] = (int) ways;
        }

        System.out.println(dp[target]);
        input.close();
    }
}
