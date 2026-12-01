import java.util.*;
public class removing_digits_greedy{
    static int greedy(int n){
        int steps=0;
        while(n>0){
            int big=0;
            int x=n;
            while(x>0){
                if(x%10>big)big=x%10;
                x=x/10;
            }
            n=n-big;
            steps++;
        }
        return steps;
    }
    static void test(){
        System.out.println("greedy rule: subtract the biggest digit every time");
        int limit=5000;
        int[] dp=new int[limit+1];
        int wrong=0;
        for(int i=1;i<=limit;i++){
            dp[i]=i;
            int x=i;
            while(x>0){
                int d=x%10;
                if(d!=0&&dp[i-d]+1<dp[i])dp[i]=dp[i-d]+1;
                x=x/10;
            }
            if(dp[i]!=greedy(i))wrong++;
        }
        System.out.println("compared greedy with dp for 1 to "+limit+", wrong answers = "+wrong);
        if(wrong==0)System.out.println("no case failed so greedy works for this problem");
    }
    public static void main(String[] args){
        if(args.length>0){
            test();
            return;
        }
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(greedy(n));
    }
}
