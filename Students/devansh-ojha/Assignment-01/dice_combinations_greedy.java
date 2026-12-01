import java.util.Scanner;

public class dice_combinations_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int remaining = n;
        int count = 0;
        String seq = "";
        while (remaining > 0) {
            int face = Math.min(6, remaining);
            seq += face + " ";
            remaining -= face;
        }
        count = 1;

        System.out.println(count);
        System.err.println("sequence: " + seq);
    }
}
