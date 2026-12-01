import java.util.*;
public class dice_combinations_memoization{
    static int mod=1000000007;
    static int[] memo;
    static int ways(int sum){
        if(sum==0)return 1;
        if(memo[sum]!=-1)return memo[sum];
        long total=0;
        for(int d=1;d<=6;d++){
            if(sum-d>=0)total+=ways(sum-d);
        }
        memo[sum]=(int)(total%mod);
        return memo[sum];
    }
    public static void main(String[] args)throws Exception{
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        memo=new int[n+1];
        Arrays.fill(memo,-1);
        Thread t=new Thread(null,()->System.out.println(ways(n)),"t",1<<29);
        t.start();
        t.join();
    }
}
