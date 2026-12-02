class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean vis[] = new boolean[n + 1];
        int count = 0;

        for(int i = 0; i < n; i++)
        {
            if(!vis[i])
            {
                count++;
                dfs(i, vis, isConnected, n);
            }
        }
        return count;
    }
    void dfs(int node, boolean vis[], int isConnected[][], int n)
    {
        vis[node] = true;
        for(int i = 0; i < n; i++)
        {
            if(isConnected[node][i] == 1 && !vis[i])
            {
                dfs(i, vis, isConnected, n);
            }
        }
    }
}
