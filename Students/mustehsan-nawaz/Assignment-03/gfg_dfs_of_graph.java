class Solution {

    void dfs(int start, ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> res) {
        vis[start] = true;
        res.add(start);
        for (int neighbour : adj.get(start)) {
            if (!vis[neighbour])
                dfs(neighbour, adj, vis, res);
        }
    }

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code herer
        boolean[] vis = new boolean[adj.size()];

        ArrayList<Integer> res = new ArrayList<>();

        dfs(0, adj, vis, res);

        return res;

    }
}