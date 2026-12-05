import java.util.Arrays;
import java.util.Scanner;

public class dice_combinations_memoization {
    static final int MOD = 1000000007;

    static int[] memo;

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }
        int n = scanner.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(countWays(n));
        scanner.close();
    }
    static int countWays(int total) {
        if (total == 0) {
            return 1;
        }
        if (memo[total] != -1) {
            return memo[total];
        }
        long ways = 0;
        for (int die = 1; die <= 6 && die <= total; die++) {
            ways = (ways + countWays(total - die)) % MOD;
        }
        memo[total] = (int) ways;
        return memo[total];
    }
}
