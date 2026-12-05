import java.io.*;

public class DiceCombinationsMemo {
    static final long MOD = 1_000_000_007L;
    static long[] memo;

    static long ways(int s) {
        if (s == 0) return 1;
        if (memo[s] != -1) return memo[s];
        long total = 0;
        for (int d = 1; d <= 6 && d <= s; d++) {
            total += ways(s - d);
        }
        return memo[s] = total % MOD;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final int n = Integer.parseInt(br.readLine().trim());
        memo = new long[n + 1];
        java.util.Arrays.fill(memo, -1);
        // recursion depth can reach n, so use a big stack
        Thread t = new Thread(null, () -> System.out.println(ways(n)), "solver", 1L << 29);
        t.start();
        t.join();
    }
}