import java.util.Arrays;
import java.util.Scanner;

public class RemovingDigitsMemoization {
    private static int[] memo;

    private static int solve(int n) {
        if (n == 0) return 0;
        if (memo[n] != -1) return memo[n];

        int best = Integer.MAX_VALUE;
        int x = n;

        while (x > 0) {
            int digit = x % 10;
            if (digit != 0) {
                best = Math.min(best, 1 + solve(n - digit));
            }
            x /= 10;
        }
        return memo[n] = best;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(solve(n));
    }
}
