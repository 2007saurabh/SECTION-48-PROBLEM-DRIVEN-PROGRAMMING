import java.util.*;
import java.lang.*;
import java.io.*;
 
class removing_digits_memoization
{
    static int[] dp;
    public static int[] fun1(int n, String s){
        int[] arr = new int[s.length()];
        int num = 0;
        int counter = s.length() - 1;
        
        while(n != 0){
            num = n % 10;
            n = n / 10;
            arr[counter] = num;
            counter--;
        }
        return arr;
    }
    public static int fun2(int n){
        if (dp[n] != Integer.MAX_VALUE){
            return dp[n];
        } 
        String s = Integer.toString(n);
        int[] arr = new int[s.length()];
        arr = fun1(n, s);
        for(int i = 0; i < s.length(); i++){
            if(arr[i] == 0) continue;
            dp[n] = Math.min(dp[n], 1 + fun2(n - arr[i]));
        }
        return dp[n];
    }
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        dp = new int[input + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        fun2(input);
        System.out.println(dp[input]);
	}
}

