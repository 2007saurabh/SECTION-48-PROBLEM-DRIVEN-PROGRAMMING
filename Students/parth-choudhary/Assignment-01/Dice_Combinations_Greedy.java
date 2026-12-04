import java.io.BufferedReader;
import java.io.InputStreamReader;

// Demonstrates one greedy sequence; this does not count all ordered dice rolls.
public class Dice_Combinations_Greedy {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int remaining = Integer.parseInt(reader.readLine().trim());

        StringBuilder sequence = new StringBuilder();
        while (remaining > 0) {
            int face = Math.min(6, remaining);
            if (sequence.length() > 0) {
                sequence.append(' ');
            }
            sequence.append(face);
            remaining -= face;
        }

        System.out.println(sequence);
    }
}