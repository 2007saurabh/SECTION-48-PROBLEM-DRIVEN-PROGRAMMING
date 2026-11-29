import java.util.*;

public class removing_digits_greedy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int steps = 0;

        while (n > 0) {
            int temp = n;
            int maxDig = 0;

            while (temp > 0) {
                maxDig = Math.max(maxDig, temp % 10);
                temp /= 10;
            }

            n -= maxDig;
            steps++;
        }

        System.out.print(steps);

    }
}
