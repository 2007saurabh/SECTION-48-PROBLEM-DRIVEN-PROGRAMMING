import java.util.Scanner;

/*
 * Greedy experiment for Dice Combinations.
 *
 * Choice rule: always choose the largest die value (at most 6) that does
 * not exceed the remaining sum.
 *
 * IMPORTANT: This only constructs ONE sequence. It does NOT count all
 * ordered combinations, so it is not a correct solution to Dice Combinations.
 * Counterexample: n = 3. Greedy constructs [3], but the correct answer is 4:
 * [1,1,1], [1,2], [2,1], [3].
 */
public class dice_combinations_greedy {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int remaining = sc.nextInt();
        StringBuilder sequence = new StringBuilder();
        int diceCount = 0;

        while (remaining > 0) {
            int chosenDie = Math.min(6, remaining);
            if (diceCount > 0) {
                sequence.append(" ");
            }
            sequence.append(chosenDie);
            remaining -= chosenDie;
            diceCount++;
        }

        System.out.println("Greedy sequence: " + sequence);
        System.out.println("Number of dice in this one sequence: " + diceCount);
        System.out.println("This is NOT the total number of ordered combinations.");

        sc.close();
    }
}
