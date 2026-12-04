import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class dice_combinations_memoization {
    static final int MOD = 1000000007;
    static int[] memo;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null)
            return;
        int n = Integer.parseInt(line.trim());
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        memo[0] = 1;
        Deque<Integer> stack = new ArrayDeque<Integer>();
        stack.push(n);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (memo[current] != -1)
                continue;
            long ways = 0;
            boolean waiting = false;
            for (int die = 1; die <= 6; die++) {
                int previous = current - die;
                if (previous < 0)
                    continue;
                if (memo[previous] == -1) {
                    waiting = true;
                    stack.push(current);
                    stack.push(previous);
                    break;
                }
                ways += memo[previous];
            }
            if (!waiting)
                memo[current] = (int) (ways % MOD);
        }
        System.out.println(memo[n]);
    }
}
