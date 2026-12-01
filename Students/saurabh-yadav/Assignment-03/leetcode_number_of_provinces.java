class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] vis=new boolean[n];
        int p=0;

        for (int i=0; i<n; i++){
            if (!vis[i]){
                p++;
                dfs(isConnected, vis, i);
            }
        }
        return p;
        
    }
    private void dfs(int[][] isConnected, boolean[] vis, int cty){
        vis[cty]=true;
        for (int i=0; i<isConnected.length; i++){
            if (isConnected[cty][i]==1 && !vis[i] ){
                dfs(isConnected, vis, i);
            }
        }

    }
}
