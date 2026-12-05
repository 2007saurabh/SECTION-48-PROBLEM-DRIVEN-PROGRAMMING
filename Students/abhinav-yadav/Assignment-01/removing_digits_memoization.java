import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class removing_digits_memoization {
    static int[] memo;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null)
            return;
        int n = Integer.parseInt(line.trim());
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        memo[0] = 0;
        Deque<Integer> stack = new ArrayDeque<Integer>();
        stack.push(n);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (memo[current] != -1)
                continue;
            int result = Integer.MAX_VALUE;
            boolean waiting = false;
            int temp = current;
            while (temp > 0) {
                int digit = temp % 10;
                temp /= 10;
                if (digit == 0)
                    continue;
                int previous = current - digit;
                if (memo[previous] == -1) {
                    waiting = true;
                    stack.push(current);
                    stack.push(previous);
                    break;
                }
                result = Math.min(result, 1 + memo[previous]);
            }
            if (!waiting)
                memo[current] = result;
        }
        System.out.println(memo[n]);
    }
}
