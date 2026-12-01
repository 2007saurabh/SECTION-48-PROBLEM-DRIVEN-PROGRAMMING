
import java.util.*;

public class RemovingDigitsGreedy {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int operations = 0;

        while (number != 0) {

            int value = number;
            int largest = 0;

            while (value != 0) {

                int digit = value % 10;

                if (digit > largest) {
                    largest = digit;
                }

                value = value / 10;
            }

            number = number - largest;
            operations++;
        }

        System.out.println(operations);

        input.close();
    }
}
