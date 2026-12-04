import java.util.*;

class Solution{
    static int[] dp;

    static int fun (int n){

        if (n == 0){
            return 0;
        }

        if (dp[n] != -1){
            return dp[n];
        }

        int min = Integer.MAX_VALUE;
        int num = n;

        while (num > 0){
            int digit = num % 10;

            if (digit != 0){
                min = Math.min(min, 1 + fun (n - digit));
            }

            num = num / 10;
        }

        return dp[n] = min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        dp = new int[n + 1];
        Arrays.fill(dp, -1);

        System.out.println(fun (n));
    }
}