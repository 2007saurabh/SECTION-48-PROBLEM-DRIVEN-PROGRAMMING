import java.util.*;
class removing_digits_memoization 
{
    static int[] memo;
    static int fun(int n) 
    {
        if (n == 0) 
        {
            return 0;
        }
        if (memo[n] != -1) 
        {
            return memo[n];
        }
        int answer = Integer.MAX_VALUE;
        int temp = n;
      
        while (temp > 0) 
        {
            int digit = temp % 10;
            if (digit != 0) 
            {
                answer = Math.min(answer, 1 + fun(n - digit));
            }
            temp = temp / 10;
        }
        memo[n] = answer;
        return answer;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println(fun(n));
    }
}
