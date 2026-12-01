import java.util.Scanner;

public class removing_digits_tabulation {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int[] dp = new int[number + 1];

        // Zero already requires zero operations.
        dp[0] = 0;

        for (int value = 1; value <= number; value++) {
            int best = Integer.MAX_VALUE;
            int current = value;

            while (current > 0) {
                int digit = current % 10;

                if (digit > 0) {
                    best = Math.min(best, 1 + dp[value - digit]);
                }

                current /= 10;
            }

            dp[value] = best;
        }

        System.out.println(dp[number]);
        input.close();
    }
}
