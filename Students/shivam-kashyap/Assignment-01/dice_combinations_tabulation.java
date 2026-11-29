import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long mod = 1000000007;

        long[] ways = new long[n + 1];

        ways[0] = 1;

        for (int sum = 1; sum <= n; sum++) {

            for (int dice = 1; dice <= 6; dice++) {

                if (sum - dice >= 0) {
                    ways[sum] = (ways[sum] + ways[sum - dice]) % mod;
                }
            }
        }

        System.out.println(ways[n]);

        sc.close();
    }
}