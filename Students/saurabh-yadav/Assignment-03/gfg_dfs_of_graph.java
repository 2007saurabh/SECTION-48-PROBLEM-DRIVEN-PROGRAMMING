import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int v = adj.size();
        boolean[] vis = new boolean[v];
        ArrayList<Integer> result = new ArrayList<>();

        dfsHelper(0, adj, vis, result);
        return result;
    }

    private void dfsHelper(int node, ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> result) {
        vis[node] = true;
        result.add(node);

        // Traverse neighbors in exact left-to-right adjacency list order
        for (int neighbor : adj.get(node)) {
            if (!vis[neighbor]) {
                dfsHelper(neighbor, adj, vis, result);
            }
        }
    }
}
