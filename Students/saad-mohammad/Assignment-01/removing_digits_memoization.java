import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_memoization {

    /*
     * Top-down memoization using an explicit stack.
     * This avoids Java call-stack overflow for large input values.
     * memo[value] stores the minimum operations needed to reach zero.
     */
    private static int findMinSteps(int number) {
        int[] memo = new int[number + 1];
        Arrays.fill(memo, -1);
        memo[0] = 0;

        int[] stack = new int[number + 1];
        int top = 0;
        stack[top] = number;

        while (top >= 0) {
            int value = stack[top];

            if (memo[value] != -1) {
                top--;
                continue;
            }

            boolean dependencyFound = false;
            int current = value;

            while (current > 0) {
                int digit = current % 10;

                if (digit > 0 && memo[value - digit] == -1) {
                    stack[++top] = value - digit;
                    dependencyFound = true;
                    break;
                }

                current /= 10;
            }

            if (!dependencyFound) {
                int best = Integer.MAX_VALUE;
                current = value;

                while (current > 0) {
                    int digit = current % 10;

                    if (digit > 0) {
                        best = Math.min(best, 1 + memo[value - digit]);
                    }

                    current /= 10;
                }

                memo[value] = best;
            }
        }

        return memo[number];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        System.out.println(findMinSteps(number));

        input.close();
    }
}
