import java.util.Scanner;

public class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int best = Integer.MAX_VALUE;
            String s = String.valueOf(i);
            for (int k = 0; k < s.length(); k++) {
                int d = s.charAt(k) - '0';
                if (d > 0) {
                    best = Math.min(best, dp[i - d] + 1);
                }
            }
            dp[i] = best;
        }
        System.out.println(dp[n]);
    }
}
