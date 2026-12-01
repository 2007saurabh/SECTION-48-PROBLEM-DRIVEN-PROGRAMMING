import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] steps = new int[n + 1];

        Arrays.fill(steps, Integer.MAX_VALUE);

        steps[0] = 0;

        for (int i = 1; i <= n; i++) {

            int value = i;

            while (value > 0) {

                int digit = value % 10;
                value = value / 10;

                if (digit != 0) {
                    steps[i] = Math.min(steps[i], 1 + steps[i - digit]);
                }
            }
        }

        System.out.println(steps[n]);

        sc.close();
    }
}