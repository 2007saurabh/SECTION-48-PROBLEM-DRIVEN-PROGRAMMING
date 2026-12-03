import java.io.*;

public class RemovingDigitsMemo {
    static int[] memo;

    static int minSteps(int x) {
        if (x == 0) return 0;
        if (memo[x] != -1) return memo[x];
        int best = Integer.MAX_VALUE;
        for (int t = x; t > 0; t /= 10) {
            int d = t % 10;
            if (d > 0) best = Math.min(best, 1 + minSteps(x - d));
        }
        return memo[x] = best;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        final int n = Integer.parseInt(br.readLine().trim());
        memo = new int[n + 1];
        java.util.Arrays.fill(memo, -1);
        Thread t = new Thread(null, () -> System.out.println(minSteps(n)), "solver", 1L << 29);
        t.start();
        t.join();
    }
}