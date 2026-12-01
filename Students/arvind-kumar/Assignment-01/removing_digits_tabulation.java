import java.util.*;
public class removing_digits_tabulation{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] dp=new int[n+1];
        for(int i=1;i<=n;i++){
            dp[i]=i;
            int x=i;
            while(x>0){
                int d=x%10;
                x=x/10;
                if(d==0)continue;
                if(dp[i-d]+1<dp[i])dp[i]=dp[i-d]+1;
            }
        }
        System.out.println(dp[n]);
    }
}
