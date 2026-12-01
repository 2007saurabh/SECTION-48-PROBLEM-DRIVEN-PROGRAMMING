import java.util.Arrays;
import java.util.Scanner;

public class dice_combinations_memoization {

    private static final int MOD = 1_000_000_007;

    /*
     * Top-down memoization using an explicit stack.
     * This avoids Java call-stack overflow for large CSES input values.
     * memo[sum] stores the number of ordered ways to make 'sum'.
     */
    private static int countWays(int target) {
        int[] memo = new int[target + 1];
        Arrays.fill(memo, -1);
        memo[0] = 1;

        int[] stack = new int[target + 1];
        int top = 0;
        stack[top] = target;

        while (top >= 0) {
            int sum = stack[top];

            if (memo[sum] != -1) {
                top--;
                continue;
            }

            boolean dependencyFound = false;

            for (int dice = 1; dice <= 6 && dice <= sum; dice++) {
                int next = sum - dice;

                if (memo[next] == -1) {
                    stack[++top] = next;
                    dependencyFound = true;
                    break;
                }
            }

            if (!dependencyFound) {
                long ways = 0;

                for (int dice = 1; dice <= 6 && dice <= sum; dice++) {
                    ways += memo[sum - dice];
                    ways %= MOD;
                }

                memo[sum] = (int) ways;
            }
        }

        return memo[target];
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int target = input.nextInt();
        System.out.println(countWays(target));

        input.close();
    }
}
