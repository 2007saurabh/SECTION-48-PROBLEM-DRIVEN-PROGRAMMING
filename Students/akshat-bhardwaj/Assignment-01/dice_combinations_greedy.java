import java.util.*;
import java.lang.*;
import java.io.*;
 
class dice_combinations_greedy
{
    static long[] dp;
    static long mod = 1000000007;
    public static long fun(int n){
        if(n < 0){
            return 0;
        }
        if(dp[n] != -1){
            return dp[n];
        }
        if(n == 0 || n == 1){
            dp[n] = 1;
            return 1;
        }
        
        dp[n] = (fun(n - 1)+fun(n - 2)+fun(n - 3)+fun(n - 4)+fun(n - 5)+fun(n - 6)) % mod;
        
        return dp[n];
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner (System.in);
		int input = sc.nextInt();
	    dp = new long[input + 1];
	    Arrays.fill(dp, -1);
		System.out.print(fun(input));
	}
}

