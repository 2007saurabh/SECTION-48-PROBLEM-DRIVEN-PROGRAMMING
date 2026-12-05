import java.util.*;
public class dice_combinations_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dice = {6, 5, 4, 3, 2, 1};
        int remaining = n;
        int count = 0;

        while (remaining > 0) {
            for (int d : dice) {
                if (d <= remaining) {
                    remaining -= d;
                    count++;
                    break;
                }
            }
        }

        System.out.println(count);
        sc.close();
    }
}