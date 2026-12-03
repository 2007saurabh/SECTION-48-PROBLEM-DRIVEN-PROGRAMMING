class Solution 
{
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) 
    {
        int n = adj.size();
        boolean vis[] = new boolean[n];
        ArrayList<Integer> res = new ArrayList<>();
        dfs(0, adj, vis, res);
        return res;
    }
    void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean vis[], ArrayList<Integer> res)
    {
        vis[node] = true;
        res.add(node);     
        for(int neighbor : adj.get(node))
        {
            if(!vis[neighbor])
            {
                dfs(neighbor, adj, vis, res);
            }
        }
    }
}
