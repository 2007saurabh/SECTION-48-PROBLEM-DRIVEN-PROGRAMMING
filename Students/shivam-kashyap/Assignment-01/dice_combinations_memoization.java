import java.util.*;

class Main {

    static long[] dp;
    static long mod = 1000000007;

    static long findWays(int n) {

        if (n == 0) {
            return 1;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        long count = 0;

        for (int dice = 1; dice <= 6; dice++) {
            if (n >= dice) {
                count = (count + findWays(n - dice)) % mod;
            }
        }

        dp[n] = count;
        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new long[n + 1];
        Arrays.fill(dp, -1);

        long result = findWays(n);

        System.out.println(result);

        sc.close();
    }
}