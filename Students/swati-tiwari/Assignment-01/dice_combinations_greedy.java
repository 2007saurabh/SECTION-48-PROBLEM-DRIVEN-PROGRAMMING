import java.util.Scanner;
class dice_combinations_greedy 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rem = n;
        int steps = 0;

        while (rem > 0) {
            int choice = Math.min(6, rem);
            rem = rem - choice;
            steps++;
        }
        System.out.println("Number of dice in one sequence: " + steps);
    }
}
