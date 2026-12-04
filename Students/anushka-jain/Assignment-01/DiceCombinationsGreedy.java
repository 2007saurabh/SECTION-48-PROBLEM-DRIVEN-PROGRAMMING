import java.io.*;

// CSES 1633 - Dice Combinations (greedy attempt)
// Rule tried: always throw the largest die that still fits.
// This builds only ONE sequence, so the answer is always 1.
// NOT correct: the problem counts all sequences, and a greedy rule keeps one choice per step.
// Fails: n=2 (expected 2), n=3 (4), n=4 (8), n=6 (32). It only works for n=1.
// Any other fixed rule (smallest die, etc.) fails the same way.
public class DiceCombinationsGreedy {
    static long greedy(int n) {
        int remaining = n;
        while (remaining > 0) {
            remaining -= Math.min(6, remaining); // largest die that fits
        }
        return 1; // one sequence built
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        System.out.println(greedy(n)); // wrong for n >= 2
    }
}