import java.util.Scanner;

public class dice_combinations_greedy{
    static final int MOD =1000000007;
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n=sc.nextInt();
        //Greedy choice for a single sequence:use the largest die that does not pass n.
        //This greedy attempt fails for Dice Combinations,so it is not used as a solution.
        //For n=7,choosing 6 then 1 produces only 1 sequence,while 7 also has other sequences.
        //There is no valid greedy counting answer:use every possible die in the exact recurrence.
        int[] dp=new int[n+1];
        dp[0]=1;
        for(int i=1;i<=n;i++){
            long sum=0;
            for(int die=1;die<=6 && die<=i;die++){
                sum+=dp[i-die];
            }
            dp[i]=(int)(sum%MOD);
        }
        System.out.println(dp[n]);
    }
}
