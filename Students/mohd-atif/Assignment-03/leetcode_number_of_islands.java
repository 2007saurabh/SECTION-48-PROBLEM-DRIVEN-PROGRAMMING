
class Solution{
    int m,n;
    int[][] d={{1,0},{-1,0},{0,1},{0,-1}};
    public int numIslands(char[][] g){
        m=g.length;
        n=g[0].length;
        int c=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(g[i][j]=='1'){
                    c++;
                    dfs(g,i,j);
                }
            }
        }
        return c;
    }
    void dfs(char[][] g,int r,int c){
        if(r<0||c<0||r>=m||c>=n||g[r][c]!='1')return;
        g[r][c]='0';
        for(int[] x:d)dfs(g,r+x[0],c+x[1]);
    }
}
