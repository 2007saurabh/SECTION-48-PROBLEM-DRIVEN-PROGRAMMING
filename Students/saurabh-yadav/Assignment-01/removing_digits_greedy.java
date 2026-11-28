import java.util.*;

public class removing_digits_greedy {
    public static void main(String[] args) {
      Scanner sc= new Scanner (System.in);
      if (!sc.hasNextInt()) return;

      int n=sc.nextInt();
      int steps=0;

      while(n>0){
        int maxDigit=0;
        int temp=n;

        while(temp>0){
          int digit=temp%10;
          if (digit>maxDigit){
            maxDigit=digit;
          }
          temp /=10;
        }
        n -=maxDigit;
        steps++;
      }
      System.out.println(steps);
      sc.close();
    }
}