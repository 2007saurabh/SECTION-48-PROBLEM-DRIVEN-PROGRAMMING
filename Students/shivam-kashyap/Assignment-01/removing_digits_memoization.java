import java.util.*;

class Main {

    static int[] dp;

    static int findMinSteps(int n) {

        if (n == 0) {
            return 0;
        }

        if (dp[n] != -1) {
            return dp[n];
        }

        int num = n;
        int answer = Integer.MAX_VALUE;

        while (num > 0) {
            int digit = num % 10;
            num = num / 10;

            if (digit != 0) {
                answer = Math.min(answer, 1 + findMinSteps(n - digit));
            }
        }

        dp[n] = answer;
        return dp[n];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        System.out.println(findMinSteps(n));

        sc.close();
    }
}