import java.util.Scanner;

public class removing_digits_greedy{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        if(!sc.hasNextInt()) return;
        int n =sc.nextInt();
        int steps = 0;
        //Choice rule:remove the largest digit of the current number.
        //This greedy rule is optimal for Removing Digits.
        //Test:27 takes 5 steps:27,20,18,10,9,0.
        while(n>0){
            int maxDigit= 0, temp = n;
            while(temp>0){
                maxDigit =Math.max(maxDigit,temp%10);
                temp/=10;
            }
            n-=maxDigit;
            steps++;
        }
        System.out.println(steps);
    }
}
