import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_memoization {
    static int[] memo;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        memo[0] = 0;
        System.out.println(minimumSteps(n));
        scanner.close();
    }
    static int minimumSteps(int number) {
        if (memo[number] != -1) {
            return memo[number];
        }
        int minm = Integer.MAX_VALUE;
        int remaining = number;
        while (remaining > 0) {
            int digit = remaining % 10;
            remaining /= 10;
            if (digit > 0) {
                minm = Math.min(
                    minm,
                    1 + minimumSteps(number - digit)
                );
            }
        }
        memo[number] = minm;
        return memo[number];
    }
}
