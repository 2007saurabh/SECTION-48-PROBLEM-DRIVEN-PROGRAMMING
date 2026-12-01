public class DiceCombinationsMemo{
    static final int MOD = 1000000007;
    static int[] memo;
    static int solve(int n){
        if(n== 0) return 1;
        if(n<0) return 0;
        if(memo[n] != -1) return memo[n];
        long ways =0;
        for (int i=1;i<=6;i++){
            ways+=solve(n-i);
        }
        return memo[n]=(int)(ways%MOD);
    }
    public static void main(String[] args) throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String line=br.readLine();
        if (line==null) return;
        int n = Integer.parseInt(line.trim());
        memo=new int[n+1];
        Arrays.fill(memo,-1);
        System.out.println(solve(n));
    }
}
