import java.util.*;

public class removing_digits_memoization {

    static int[] dp;

    static int solve(int n) {

        if (n == 0)
            return 0;

        if (dp[n] != -1)
            return dp[n];

        int minSteps = Integer.MAX_VALUE;

        int temp = n;

        while (temp > 0) {
            int dig = temp % 10;

            if (dig != 0)
                minSteps = Math.min(minSteps, 1 + solve(n - dig));

            temp /= 10;
        }

        return dp[n] = minSteps;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new int[n + 1];

        Arrays.fill(dp, -1);

        System.out.print(solve(n));
    }
}
