import java.io.*;

public class RemovingDigitsTab {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());

        int[] dp = new int[n + 1]; // dp[i] = min steps to reduce i to 0
        for (int i = 1; i <= n; i++) {
            int best = Integer.MAX_VALUE;
            for (int x = i; x > 0; x /= 10) {
                int d = x % 10;
                if (d > 0) best = Math.min(best, dp[i - d] + 1);
            }
            dp[i] = best;
        }
        System.out.println(dp[n]);
    }
}