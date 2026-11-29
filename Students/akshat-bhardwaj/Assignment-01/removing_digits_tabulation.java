import java.util.*;
 
class removing_digits_tabulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
 
        int[] dp = new int[n + 1];
 
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
 
        for (int i = 1; i <= n; i++) {
            int temp = i;
 
            while (temp > 0) {
                int digit = temp % 10;
                temp = temp / 10;
 
                if (digit == 0) continue;
 
                dp[i] = Math.min(dp[i], 1 + dp[i - digit]);
            }
        }
 
        System.out.println(dp[n]);
    }
}

