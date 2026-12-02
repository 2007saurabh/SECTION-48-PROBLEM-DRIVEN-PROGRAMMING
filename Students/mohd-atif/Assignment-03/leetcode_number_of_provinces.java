
class Solution{
    public int findCircleNum(int[][] g){
        int n=g.length,c=0;
        boolean[] v=new boolean[n];
        for(int i=0;i<n;i++){
            if(!v[i]){
                c++;
                dfs(g,v,i);
            }
        }
        return c;
    }
    void dfs(int[][] g,boolean[] v,int u){
        v[u]=true;
        for(int j=0;j<g.length;j++){
            if(g[u][j]==1&&!v[j])dfs(g,v,j);
        }
    }
}
