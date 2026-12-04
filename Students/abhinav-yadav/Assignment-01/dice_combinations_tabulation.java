import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class dice_combinations_tabulation {
    static final int MOD = 1000000007;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null)
            return;
        int n = Integer.parseInt(line.trim());
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            long sum = 0;
            for (int d = 1; d <= 6 && i - d >= 0; d++) {
                sum += dp[i - d];
            }
            dp[i] = (int) (sum % MOD);
        }
        System.out.println(dp[n]);
    }
}
