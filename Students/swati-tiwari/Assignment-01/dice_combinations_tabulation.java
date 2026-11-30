import java.util.*;
class dice_combinations_tabulation 
{
    static final int MOD = 1000000007;
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[n + 1];
        dp[0] = 1; // One way to make sum zero: choose no dice.

        for (int sum = 1; sum <= n; sum++) 
        {
            long ways = 0;
            for (int dice = 1; dice <= 6; dice++) 
            {
                if (sum - dice >= 0) 
                {
                    ways = (ways + dp[sum - dice]) % MOD;
                }
            }
            dp[sum] = (int) ways;
        }
        System.out.println(dp[n]);
    }
}
