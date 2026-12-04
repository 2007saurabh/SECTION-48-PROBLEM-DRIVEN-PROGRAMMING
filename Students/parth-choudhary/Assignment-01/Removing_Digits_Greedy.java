import java.io.BufferedReader;
import java.io.InputStreamReader;

// Demonstrates the largest-digit heuristic; it is not guaranteed to be optimal.
public class Removing_Digits_Greedy {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int value = Integer.parseInt(reader.readLine().trim());

        int steps = 0;
        while (value > 0) {
            int largestDigit = 0;
            for (int digits = value; digits > 0; digits /= 10) {
                largestDigit = Math.max(largestDigit, digits % 10);
            }
            value -= largestDigit;
            steps++;
        }

        System.out.println(steps);
    }
}