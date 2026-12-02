import java.util.Arrays;
import java.util.Scanner;

public class dice_combinations_memoization {
    static final long MOD = 1_000_000_007L;
    static long[] memo;

    static long ways(int n) {
        if(n == 0) return 1;
        if(memo[n] != -1) return memo[n];
        long total = 0;

        for(int d = 1; d <= 6; d++) {
            if(n - d >= 0) {
                total += ways(n - d);
            }
        }
        memo[n] = total % MOD;
        return memo[n];
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        final int n = sc.nextInt();
        memo = new long[n + 1];

        Arrays.fill(memo, -1);
        final long[] result = new long[1];
       
        Thread t = new Thread(null, () -> result[0] = ways(n), "dp", 1L << 28);
        t.start();
        t.join();
        System.out.println(result[0]);
    }
}