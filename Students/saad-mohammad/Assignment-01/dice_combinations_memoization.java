
import java.util.*;

public class DiceWays {

    static final int MOD = 1000000007;
    static int[] memo;

    static int countWays(int sum) {

        if (sum == 0) {
            return 1;
        }

        if (sum < 0) {
            return 0;
        }

        if (memo[sum] != -1) {
            return memo[sum];
        }

        int result = 0;

        int dice = 1;
        while (dice <= 6) {
            result = (int)((result + (long)countWays(sum - dice)) % MOD);
            dice++;
        }

        memo[sum] = result;

        return result;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int target = input.nextInt();

        memo = new int[target + 1];
        Arrays.fill(memo, -1);

        int answer = countWays(target);

        System.out.println(answer);

        input.close();
    }
}
