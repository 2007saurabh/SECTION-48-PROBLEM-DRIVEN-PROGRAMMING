import java.util.*;

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int steps = 0;

        while (n > 0) {

            int max = 0;
            int num = n;

            while (num > 0) {
                
                int digit = num % 10;
                max = Math.max(max, digit);
                num = num / 10;
            }

            n = n - max;
            steps++;
        }

        System.out.println(steps);
    }
}