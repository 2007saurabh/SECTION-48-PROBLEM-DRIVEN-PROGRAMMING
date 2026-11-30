//dice_combinations_greedy
import java.util.*;

public class dice_combinations_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();
        int count = 0;

        while (n > 0) {
            int dice = Math.min(n, 6);
            n -= dice;
            count++;
        }

        System.out.println(count);
    }
}

//dice_combinations_memoization
import java.util.*;

public class dice_combinations_memoization {

    static final int MOD = 1000000007;

    // Problem: Dice Combinations
    // Approach: Dynamic Programming - Memoization

    static int fun(int n, int[] dp) {
        if (n == 0) return 1;
        if (n < 0) return 0;

        if (dp[n] != -1) return dp[n];

        long ans = 0;

        for (int i = 1; i <= 6; i++) {
            ans = (ans + fun(n - i, dp)) % MOD;
        }

        return dp[n] = (int) ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fun(n, dp));
    }
}

//dice_combinations_tabulation
import java.util.*;

public class dice_combinations_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Problem: Dice Combinations
        // Approach: Dynamic Programming - Tabulation

        int n = sc.nextInt();

        int MOD = 1000000007;
        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 6; j++) {
                if (i - j >= 0) {
                    dp[i] = (int) ((dp[i] + (long) dp[i - j]) % MOD);
                }
            }
        }

        System.out.println(dp[n]);
    }
}

//removing_digits_greedy
import java.util.*;

public class removing_digits_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Problem: Removing Digits
        // Approach: Greedy
        // Choice: Always subtract the largest non-zero digit.
        // Limitation: This strategy is not guaranteed to be optimal.

        int n = sc.nextInt();
        int count = 0;

        while (n > 0) {
            int temp = n;
            int maxDigit = 0;

            while (temp > 0) {
                int digit = temp % 10;
                maxDigit = Math.max(maxDigit, digit);
                temp /= 10;
            }

            n -= maxDigit;
            count++;
        }

        System.out.println(count);
    }
}

//removing_digits_memoization
import java.util.*;

public class removing_digits_memoization {

    // Problem: Removing Digits
    // Approach: Dynamic Programming - Memoization

    static int fun(int n, int[] dp) {
        if (n == 0) return 0;

        if (dp[n] != -1) return dp[n];

        int ans = Integer.MAX_VALUE;
        int temp = n;

        while (temp > 0) {
            int digit = temp % 10;

            if (digit != 0) {
                ans = Math.min(ans, 1 + fun(n - digit, dp));
            }

            temp /= 10;
        }

        return dp[n] = ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fun(n, dp));
    }
}
//removing_digits_tabulation
import java.util.*;

public class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Problem: Removing Digits
        // Approach: Dynamic Programming - Tabulation

        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            int temp = i;

            while (temp > 0) {
                int digit = temp % 10;

                if (digit != 0) {
                    dp[i] = Math.min(dp[i], 1 + dp[i - digit]);
                }

                temp /= 10;
            }
        }

        System.out.println(dp[n]);
    }
}
