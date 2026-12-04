import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Dice_Combinations_TopDown {
    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine().trim());

        int[] ways = new int[n + 1];
        boolean[] computed = new boolean[n + 1];
        int[] stateStack = new int[n + 1];
        int[] nextFaceStack = new int[n + 1];
        ways[0] = 1;
        computed[0] = true;

        int top = 0;
        stateStack[top] = n;
        nextFaceStack[top] = 1;

        while (top >= 0) {
            int sum = stateStack[top];
            if (computed[sum]) {
                top--;
            } else if (nextFaceStack[top] <= 6) {
                int face = nextFaceStack[top]++;
                int remaining = sum - face;
                if (remaining >= 0 && !computed[remaining]) {
                    stateStack[++top] = remaining;
                    nextFaceStack[top] = 1;
                }
            } else {
                int total = 0;
                for (int face = 1; face <= 6 && face <= sum; face++) {
                    total = (int) ((total + (long) ways[sum - face]) % MOD);
                }
                ways[sum] = total;
                computed[sum] = true;
                top--;
            }
        }

        System.out.println(ways[n]);
    }
}