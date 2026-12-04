import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Removing_Digits {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine().trim());

        int[] steps = new int[n + 1];
        for (int value = 1; value <= n; value++) {
            int minimum = Integer.MAX_VALUE;
            for (int remainingDigits = value; remainingDigits > 0; remainingDigits /= 10) {
                int digit = remainingDigits % 10;
                if (digit > 0) {
                    minimum = Math.min(minimum, steps[value - digit] + 1);
                }
            }
            steps[value] = minimum;
        }

        System.out.println(steps[n]);
    }
}