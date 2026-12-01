import java.util.*;
public class dice_combinations_greedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        while (n > 0) {
            int face = Math.min(n, 6);
            n -= face;
            count++;
        }
        System.out.println(count);
    }
}