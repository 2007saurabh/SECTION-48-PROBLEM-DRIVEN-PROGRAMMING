
import java.util.*;

public class RemovingDigitsDP {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        int[] table = new int[number + 1];

        table[0] = 0;

        int value = 1;

        while (value <= number) {

            int best = Integer.MAX_VALUE;
            int current = value;

            while (current > 0) {

                int digit = current % 10;

                if (digit > 0) {

                    int moves = 1 + table[value - digit];

                    if (moves < best) {
                        best = moves;
                    }
                }

                current /= 10;
            }

            table[value] = best;
            value++;
        }

        System.out.println(table[number]);

        input.close();
    }
}
