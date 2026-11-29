import java.util.Arrays;
import java.util.Scanner;

public class dice_combinations_memoization {
    static final int MOD = 1000000007;
    static int[] memo;

    static int ways(int s) {
        if (s == 0) return 1;
        if (memo[s] != -1) return memo[s];

        long total = 0;
        for (int die = 1; die <= 6 && die <= s; die++) {
            total = (total + ways(s - die)) % MOD;
        }
        memo[s] = (int) total;
        return memo[s];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        for (int s = 1000; s < n; s += 1000) ways(s);

        System.out.println(ways(n));
    }
}
