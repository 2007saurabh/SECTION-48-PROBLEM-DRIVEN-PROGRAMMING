import java.util.Scanner;

public class dice_combinations_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int remaining = n;
        while (remaining > 0) {
            int die = Math.min(6, remaining);
            remaining -= die;
        }

        System.out.println(1);
        System.err.println("Choice rule: always take the largest die (max 6) that fits.");
        System.err.println("This greedy is NOT correct: it builds only one way, but all ways must be counted.");
        System.err.println("Tests (n: greedy vs correct) 1: 1 vs 1, 2: 1 vs 2, 3: 1 vs 4, 4: 1 vs 8, 7: 1 vs 63.");
        System.err.println("It fails for every n >= 2. Use the DP solutions for the correct answer.");
    }
}
