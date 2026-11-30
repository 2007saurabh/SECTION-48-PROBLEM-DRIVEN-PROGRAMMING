import java.util.*;

// Forward-pushing DP: from each reachable value, relax every value reachable by subtracting one digit.
class removing_digits_tabulation {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int INF = Integer.MAX_VALUE / 2;
        int[] steps = new int[n + 1];
        Arrays.fill(steps, INF);
        steps[n] = 0;

        for (int cur = n; cur > 0; cur--) {
            if (steps[cur] >= INF) continue;
            boolean[] seen = new boolean[10];
            for (int t = cur; t > 0; t /= 10) {
                seen[t % 10] = true;
            }
            for (int d = 1; d <= 9; d++) {
                if (seen[d] && cur - d >= 0) {
                    steps[cur - d] = Math.min(steps[cur - d], steps[cur] + 1);
                }
            }
        }
        System.out.println(steps[0]);
    }
}
