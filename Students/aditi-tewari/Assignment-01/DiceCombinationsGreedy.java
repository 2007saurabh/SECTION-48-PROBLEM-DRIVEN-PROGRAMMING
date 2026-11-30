public class DiceCombinations {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n =sc.nextInt();
        int rem= n;
        int steps = 0;
        while (rem >0) {
            for (int d=6;d>=1;d--) {
                if (rem >=d) {
                    rem-= d;
                    steps++;
                    break;
                }
            }
        }
        System.out.println(n > 0 ? 1 : 0);
    }
}
