public class RemovingDigit{
    static int[] memo;
    static int solve(int n){
        if(n == 0) return 0;
        if(memo[n] != -1) return memo[n];
        int res=Integer.MAX_VALUE;
        int temp=n;
        while (temp > 0){
            int d =temp%10;
            if(d > 0){
                res=Math.min(res,1+solve(n-d));
            }
            temp/=10;
        }
        return memo[n]=res;
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if(line==null) return;
        int n=Integer.parseInt(line.trim());
        memo=new int[n+1];
        Arrays.fill(memo,-1);
        System.out.println(solve(n));
    }
}
