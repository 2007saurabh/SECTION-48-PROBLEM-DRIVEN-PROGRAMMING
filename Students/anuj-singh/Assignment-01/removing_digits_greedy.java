import java.util.Scanner;

public class removing_digits_greedy {
    static int largestDigit(int x) {
        int best = 0;
        while (x > 0) {
            best = Math.max(best, x % 10);
            x /= 10;
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int steps = 0;
        while (n > 0) {
            n -= largestDigit(n);
            steps++;
        }

        System.out.println(steps);
        System.err.println("Choice rule: subtract the largest digit of the current number.");
        System.err.println("Correct here: n - largestDigit(n) never decreases as n grows, so by induction "
                + "the optimal step count never decreases and the smallest next number is best.");
        System.err.println("Tests (n: steps) 9: 1, 10: 2, 27: 5.");
    }
}
