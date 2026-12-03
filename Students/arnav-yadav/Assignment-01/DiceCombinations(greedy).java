
import java.util.*;

public class Main {

    static int mod = 1000000007;

    static int solve(int n) {

        if (n == 0) {
            return 1;
        }

        int ans = 0;

        for (int dice = 6; dice >= 1; dice--) {

            if (n >= dice) {
                ans = (ans + solve(n - dice)) % mod;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(solve(n));
    }
}
