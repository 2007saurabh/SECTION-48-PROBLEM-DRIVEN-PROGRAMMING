import java.util.Scanner;
public class DiceCombinationsGreedy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int remaining = n;
        int chosenSequenceCount = 0;

        while (remaining > 0) {
            int face = Math.min(6, remaining);
            remaining -= face;
            chosenSequenceCount++;
        }
        System.out.println(1);
    }
}
