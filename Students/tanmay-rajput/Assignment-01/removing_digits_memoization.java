import java.util.*;

// Top-down DP with an explicit "unknown" marker; digits read from the string form.
class removing_digits_memoization {
    private static final int UNKNOWN = -1;
    private static int[] best;

    private static int minSteps(int n) {
        if (n == 0) return 0;
        if (best[n] != UNKNOWN) return best[n];

        int answer = Integer.MAX_VALUE;
        for (char ch : String.valueOf(n).toCharArray()) {
            int d = ch - '0';
            if (d == 0) continue;
            answer = Math.min(answer, minSteps(n - d) + 1);
        }
        return best[n] = answer;
    }

    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        best = new int[n + 1];
        Arrays.fill(best, UNKNOWN);
        // warm the table bottom-up to avoid deep recursion
        for (int i = 1; i <= n; i++) minSteps(i);
        System.out.println(minSteps(n));
    }
}
