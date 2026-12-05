import java.util.*;
public class removing_digits_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int operations = 0;

        while (n > 0) {
            int largestDigit = 0;
            int temp = n;
            while (temp > 0) {
                int digit = temp % 10;
                largestDigit = Math.max(largestDigit, digit);
                temp /= 10;
            }
            n -= largestDigit;
            operations++;
        }

        System.out.println(operations);
        sc.close();
    }
}