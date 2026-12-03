import java.io.*;

public class DiceCombinationsTab {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        long[] dp = new long[n + 1]; // dp[i] = ways to make sum i
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int d = 1; d <= 6 && d <= i; d++) {
                dp[i] += dp[i - d];
            }
            dp[i] %= MOD;
        }
        System.out.println(dp[n]);
    }
}