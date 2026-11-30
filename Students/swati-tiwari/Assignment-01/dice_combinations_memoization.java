import java.util.Arrays;
import java.util.Scanner;
class dice_combinations_memoization 
{
    static final int MOD = 1000000007;
    static int[] memo;

    // fun(n) returns the number of ordered ways to make sum n.
    static int fun(int n) 
    {
        if (n == 0) 
        {
            return 1;
        }
        if (memo[n] != -1) 
        {
            return memo[n];
        }
        long ways = 0;

        // Try every possible last die value from 1 to 6.
        for (int dice = 1; dice <= 6; dice++) 
        {
            if (n - dice >= 0) 
            {
                ways = (ways + fun(n - dice)) % MOD;
            }
        }
        memo[n] = (int) ways;
        return memo[n];
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        System.out.println(fun(n));
    }
}
