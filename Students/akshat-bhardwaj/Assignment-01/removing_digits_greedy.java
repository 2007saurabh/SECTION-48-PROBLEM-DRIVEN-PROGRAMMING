import java.util.*;
import java.lang.*;
import java.io.*;
 
class removing_digits_greedy
{
    static int fun (int n){
        int max = Integer.MIN_VALUE;
        int num = Integer.MIN_VALUE;
        while (n != 0){
            num = n % 10;
            n = n / 10;
            max = Math.max(num, max);
        }
        return max;
    }
 
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
		int input  = sc.nextInt();
		int count = 0;
		while(input != 0){
		    input = input - fun (input);
		    count++;
		}
        System.out.print(count);
	}
}

