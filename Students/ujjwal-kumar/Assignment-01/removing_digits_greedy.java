import java.util.Scanner;

public class removing_digits_greedy{
    public static void main(String[] args){

        Scanner scanner=new Scanner(System.in);

        if(!scanner.hasNextInt()) return;
        int n =scanner.nextInt();
        int steps = 0;
        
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
