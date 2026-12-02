import java.util.Scanner;
public class RemovingDigitsGreedy {
    private static int leftmostNonZeroDigit(int n) {
        int divisor = 1;
        while (n / divisor >= 10) divisor *= 10;

        while (divisor > 0) {
            int digit = (n / divisor) % 10;
            if (digit != 0) return digit;
            divisor /= 10;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int operations = 0;

        while (n > 0) {
            int digit = leftmostNonZeroDigit(n);
            n -= digit;
            operations++;
        }

        System.out.println(operations);
    }
}
