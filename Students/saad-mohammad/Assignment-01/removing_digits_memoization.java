
import java.util.*;

public class RemovingDigitsMemo {

    static int[] memo;

    static int findMinSteps(int num) {

        if (num == 0) {
            return 0;
        }

        if (memo[num] != -1) {
            return memo[num];
        }

        int answer = Integer.MAX_VALUE;
        int current = num;

        while (current > 0) {

            int digit = current % 10;

            if (digit > 0) {

                int steps = 1 + findMinSteps(num - digit);

                if (steps < answer) {
                    answer = steps;
                }
            }

            current /= 10;
        }

        memo[num] = answer;

        return answer;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        memo = new int[number + 1];
        Arrays.fill(memo, -1);

        System.out.println(findMinSteps(number));

        input.close();
    }
}
