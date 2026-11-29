import java.util.*;

public class removing_digits_memoization {

  public static long fun(long N){

    long[] dp= new long[(int)(N+1)];
    dp[0]=0;

    for (int i=0; i<=N; i++){
      long temp=i;
      dp[i]=Integer.MAX_VALUE;
      {
        while (temp>0){
          long d=temp%10;
          dp[i]=Math.min(dp[i], 1+dp[(int)(i-d)]);
          temp/=10;
        }
      }
      
    }
    return dp[(int)N];
  }

  public static void main (String[] args) {
    Scanner sc = new Scanner (System.in);
    long N=sc.nextLong();
    System.out.println(fun(N));


    
  }


  

}