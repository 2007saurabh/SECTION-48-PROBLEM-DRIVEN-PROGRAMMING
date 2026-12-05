import java.io.*;

// CSES 1637 - Removing Digits (greedy)
// Rule: at each step subtract the largest digit of the current number.
// Greedy is optimal exactly when f(n) = min steps never decreases as n grows.
// I did not prove that in general. I checked, against the DP, that greedy equals the
// optimal answer and f is non-decreasing for every n from 1 to 1,000,000 (the full
// constraint range). So it is correct for this problem's limits; no claim beyond 10^6.
// Examples: 10->9->0 (2), 19->10->9->0 (3), 20->18->10->9->0 (4), 27 needs 5.
public class RemovingDigitsGreedy {
    static int greedy(int n) {
        int steps = 0;
        while (n > 0) {
            int maxDigit = 0;
            for (int x = n; x > 0; x /= 10) maxDigit = Math.max(maxDigit, x % 10);
            n -= maxDigit;
            steps++;
        }
        return steps;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println(greedy(Integer.parseInt(br.readLine().trim())));
    }
}