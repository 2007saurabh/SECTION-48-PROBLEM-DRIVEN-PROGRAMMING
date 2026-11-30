import java.util.*;
public class removing_digits_greedy 
{
    static int largestDigit(int num) 
    {
        int largest = 0;
        while (num > 0) 
        {
            int digit = num % 10;
            largest = Math.max(largest, digit);
            num = num / 10;
        }
        return largest;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int steps = 0;
        while (n > 0) 
        {
            int digit = largestDigit(n);
            if (digit == 0) 
            {
                break;
            }
            n = n - digit;
            steps++;
        }
        System.out.println(steps);
    }
}
