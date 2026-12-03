import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class removing_digits_tabulation {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null)
            return;
        int n = Integer.parseInt(line.trim());
        int[] dp = new int[n + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            int temp = i;
            while (temp > 0) {
                int d = temp % 10;
                if (d > 0 && dp[i - d] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[i - d] + 1);
                }
                temp /= 10;
            }
        }
        System.out.println(dp[n]);
    }
}
