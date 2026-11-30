import java.util.*;
public class dice_combinations_tabulation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int mod=1000000007;
        int[] dp=new int[n+7];
        dp[6]=1;
        for(int i=7;i<n+7;i++){
            long sum=0;
            sum=sum+dp[i-1]+dp[i-2]+dp[i-3];
            sum=sum+dp[i-4]+dp[i-5]+dp[i-6];
            dp[i]=(int)(sum%mod);
        }
        System.out.println(dp[n+6]);
    }
}
