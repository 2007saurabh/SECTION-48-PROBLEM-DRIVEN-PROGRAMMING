import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_memoization {
    static int[] memo;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        memo[0] = 0;
        System.out.println(minimumSteps(n));
        sc.close();
    }
    static int minimumSteps(int number) {
        if (memo[number] != -1) {
            return memo[number];
        }
        int minimum = Integer.MAX_VALUE;
        int remaining = number;
        while (remaining > 0) {
            int digit = remaining % 10;
            remaining /= 10;
            if (digit > 0) {
                minimum = Math.min(
                    minimum,
                    1 + minimumSteps(number - digit)
                );
            }
        }
        memo[number] = minimum;
        return memo[number];
    }
}