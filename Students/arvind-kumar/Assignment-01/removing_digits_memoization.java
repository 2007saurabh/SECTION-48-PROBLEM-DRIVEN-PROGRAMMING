import java.util.*;
public class removing_digits_memoization{
    static int[] memo;
    static int steps(int n){
        if(n==0)return 0;
        if(memo[n]!=0)return memo[n];
        int best=n;
        String s=""+n;
        for(int i=0;i<s.length();i++){
            int d=s.charAt(i)-'0';
            if(d==0)continue;
            int cur=steps(n-d)+1;
            if(cur<best)best=cur;
        }
        memo[n]=best;
        return best;
    }
    public static void main(String[] args)throws Exception{
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        memo=new int[n+1];
        Thread t=new Thread(null,()->System.out.println(steps(n)),"t",1<<29);
        t.start();
        t.join();
    }
}
