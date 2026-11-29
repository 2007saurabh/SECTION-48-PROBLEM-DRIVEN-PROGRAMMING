import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_memoization {
    static int[] memo;

    static int steps(int x) {
        if (x == 0) return 0;
        if (memo[x] != -1) return memo[x];

        int best = 1000000000;
        for (int t = x; t > 0; t /= 10) {
            int d = t % 10;
            if (d != 0) best = Math.min(best, 1 + steps(x - d));
        }
        memo[x] = best;
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        for (int x = 1000; x < n; x += 1000) steps(x);

        System.out.println(steps(n));
    }
}
