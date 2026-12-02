import java.util.Arrays;
import java.util.Scanner;

public class removing_digits_memoization {
    static int[] memo;
    static int steps(int n) {
        if(n == 0) return 0;

        if(memo[n] != -1) return memo[n];
        int best = Integer.MAX_VALUE;
        int x = n;

        while (x > 0) {
            int digit = x % 10;
            x /= 10;
            if(digit > 0) {
             best = Math.min(best, 1 + steps(n - digit));
            }
        }
        memo[n] = best;
        return best;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        final int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        final int[] result = new int[1];
        Thread t = new Thread(null, () -> result[0] = steps(n), "dp", 1L << 28);
        t.start();
        t.join();
        
        System.out.println(result[0]);
    }
}