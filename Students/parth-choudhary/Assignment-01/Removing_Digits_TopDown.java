import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Removing_Digits_TopDown {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine().trim());

        int[] steps = new int[n + 1];
        boolean[] computed = new boolean[n + 1];
        int[] stateStack = new int[n + 1];
        int[] nextDigitStack = new int[n + 1];
        computed[0] = true;

        int top = 0;
        stateStack[top] = n;
        nextDigitStack[top] = 1;

        while (top >= 0) {
            int value = stateStack[top];
            if (computed[value]) {
                top--;
            } else if (nextDigitStack[top] <= value) {
                int placeValue = nextDigitStack[top];
                nextDigitStack[top] *= 10;
                int digit = value / placeValue % 10;
                int remaining = value - digit;
                if (digit == 0) {
                    continue;
                }
                if (!computed[remaining]) {
                    stateStack[++top] = remaining;
                    nextDigitStack[top] = 1;
                }
            } else {
                int minimum = Integer.MAX_VALUE;
                for (int digits = value; digits > 0; digits /= 10) {
                    int digit = digits % 10;
                    if (digit > 0) {
                        minimum = Math.min(minimum, steps[value - digit] + 1);
                    }
                }
                steps[value] = minimum;
                computed[value] = true;
                top--;
            }
        }

        System.out.println(steps[n]);
    }
}