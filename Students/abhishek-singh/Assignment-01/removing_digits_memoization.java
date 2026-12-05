import java.util.*;
public class removing_digits_memoization {
    static int[] memo;

    static int solve(int n) {
        if (n == 0) {
            return 0;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        int minimum = Integer.MAX_VALUE;
        int temp = n;

        while (temp > 0) {
            int digit = temp % 10;
            if (digit != 0) {
                minimum = Math.min(
                    minimum,
                    1 + solve(n - digit)
                );
            }
            temp /= 10;
        }

        memo[n] = minimum;
        return memo[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(solve(n));
        sc.close();
    }
}