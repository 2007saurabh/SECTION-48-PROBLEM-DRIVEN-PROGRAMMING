import java.util.*;
public class dice_combinations_memoization {
    static final int MOD = 1000000007;
    static int[] memo;

    static int solve(int n) {
        if (n == 0) {
            return 1;
        }

        if (n < 0) {
            return 0;
        }

        if (memo[n] != -1) {
            return memo[n];
        }

        long ways = 0;
        for (int dice = 1; dice <= 6; dice++) {
            ways = (ways + solve(n - dice)) % MOD;
        }

        memo[n] = (int) ways;
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        System.out.println(solve(n));
        sc.close();
    }
}