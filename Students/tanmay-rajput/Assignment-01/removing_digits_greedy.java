import java.util.*;

// Always subtract the largest digit of the current number.
class removing_digits_greedy {
    private static int largestDigit(int value) {
        int best = 0;
        for (int v = value; v > 0; v /= 10) {
            best = Math.max(best, v % 10);
        }
        return best;
    }

    public static void main(String[] args) {
        int value = new Scanner(System.in).nextInt();
        int steps = 0;
        while (value > 0) {
            value -= largestDigit(value);
            steps++;
        }
        System.out.println(steps);
    }
}
