import java.util.Scanner;

public class removing_digits_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int steps = 0;

        while(n > 0) {
            int x = n;
            int maxDigit = 0;
            
            while(x > 0) {
                maxDigit = Math.max(maxDigit, x % 10);
                x /= 10;
            }
            n -= maxDigit;
            steps++;
        }
        System.out.println(steps);
    }
}