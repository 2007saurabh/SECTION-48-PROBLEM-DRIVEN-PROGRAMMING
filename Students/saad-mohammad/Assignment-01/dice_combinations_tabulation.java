
import java.util.*;

public class dice_combinations_tabulation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int target = input.nextInt();
        final int MOD = 1000000007;

        int[] dp = new int[target + 1];

        dp[0] = 1;

        int sum = 1;

        while (sum <= target) {

            int count = 0;

            for (int dice = 1; dice <= 6 && dice <= sum; dice++) {

                count = (int)((count + (long)dp[sum - dice]) % MOD);
            }

            dp[sum] = count;
            sum++;
        }

        System.out.println(dp[target]);

        input.close();
    }
}
