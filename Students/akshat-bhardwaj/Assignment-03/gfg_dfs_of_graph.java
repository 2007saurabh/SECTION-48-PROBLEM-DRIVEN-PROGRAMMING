class gfg_dfs_of_graph {
    public void dfs(ArrayList<ArrayList<Integer>> adj, int start, int[] vis, ArrayList<Integer> res) {
        vis[start] = 1;
        res.add(start);
        for (int i = 0; i < adj.get(start).size(); i++) {
            int nei = adj.get(start).get(i);
            if (vis[nei] == 0) {
                dfs(adj, nei, vis, res);
            }
        }
    }

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int[] vis = new int[adj.size()];
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i < adj.size(); i++) {
            if (vis[i] == 0) {
                dfs(adj, i, vis, res);
            }
        }
        return res;
    }
}   
