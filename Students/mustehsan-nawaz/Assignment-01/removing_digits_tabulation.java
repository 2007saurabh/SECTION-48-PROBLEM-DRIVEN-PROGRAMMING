import java.util.Scanner;

public class removing_digits_tabulation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] dp = new int[n + 1];

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            int minSteps = Integer.MAX_VALUE;

            int temp = i;

            while (temp > 0) {
                int dig = temp % 10;

                if (dig != 0)
                    minSteps = Math.min(minSteps, 1 + dp[i - dig]);

                temp /= 10;

            }
            dp[i] = minSteps;
        }

        System.out.print(dp[n]);
    }
}
