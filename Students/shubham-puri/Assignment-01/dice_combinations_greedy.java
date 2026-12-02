import java.util.Scanner;

public class dice_combinations_greedy {
     static final long MOD = 1_000_000_007L;
     static long greedyWays(int n) {
        return 1;
    }   
     public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(greedyWays(n) % MOD);
    }
}