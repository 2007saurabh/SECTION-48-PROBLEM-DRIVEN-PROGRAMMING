import java.util.ArrayList;

class Solution {
    public int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for (ArrayList<Integer> e : edges) {
            int u = e.get(0);
            int v = e.get(1);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis = new boolean[V];
        int cnt = 0;

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                cnt++;
                dfs(i, adj, vis);
            }
        }
        return cnt;
    }

    private void dfs(int u, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[u] = true;
        for (int nbr : adj.get(u)) {
            if (!vis[nbr]) {
                dfs(nbr, adj, vis);
            }
        }
    }
}
