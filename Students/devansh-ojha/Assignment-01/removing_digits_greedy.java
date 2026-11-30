import java.util.Scanner;

public class removing_digits_greedy {

    static int largestDigit(int x) {
        int big = 0;
        while (x > 0) {
            big = Math.max(big, x % 10);
            x = x / 10;
        }
        return big;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int steps = 0;
        while (n > 0) {
            n = n - largestDigit(n);
            steps++;
        }
        System.out.println(steps);
    }
}
