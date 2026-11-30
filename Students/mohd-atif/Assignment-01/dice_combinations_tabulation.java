import java.util.*;
public class dice_combinations_tabulation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        long[] dp=new long[n+1];
        dp[0]=1;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=6 && j<=i;j++){
                dp[i]=(dp[i] + dp[i - j])%1000000007;
            }
        }
        System.out.println(dp[n]);
    }
}