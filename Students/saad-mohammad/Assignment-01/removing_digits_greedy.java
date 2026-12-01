import java.util.Scanner;

/*
 * Greedy approach for Removing Digits.
 *
 * Choice rule: at every step, subtract the largest non-zero digit currently
 * present in the number.
 *
 * Test: n = 27 -> 27, 20, 18, 10, 9, 0 (5 operations).
 * The memoization/tabulation solutions also return 5 for this test.
 * Matching test cases do not by themselves prove that a greedy strategy is
 * always optimal; compare this implementation with DP on additional inputs.
 */
public class removing_digits_greedy {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int operations = 0;

        while (number > 0) {
            int current = number;
            int largestDigit = 0;

            while (current > 0) {
                int digit = current % 10;
                largestDigit = Math.max(largestDigit, digit);
                current /= 10;
            }

            // number > 0 guarantees at least one non-zero digit.
            number -= largestDigit;
            operations++;
        }

        System.out.println(operations);
        input.close();
    }
}
