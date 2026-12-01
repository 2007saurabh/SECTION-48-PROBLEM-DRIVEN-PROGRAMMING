
import java.util.Scanner;

public class dice_combinations_greedy {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        // Greedy: choose the largest possible dice value
        while (n > 0) {

            if (n >= 6) {
                n = n - 6;
            } else {
                n = n - n;
            }

            count++;
        }

        System.out.println(count);

        sc.close();
    }
}
