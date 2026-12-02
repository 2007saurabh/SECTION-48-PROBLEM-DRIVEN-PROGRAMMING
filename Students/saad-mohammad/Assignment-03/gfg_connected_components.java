
import java.util.*;

class GFG {

    void dfs(ArrayList<ArrayList<Integer>> adj,
             boolean[] visited, int s) {

        visited[s] = true;

        for (int v : adj.get(s)) {
            if (!visited[v]) {
                dfs(adj, visited, v);
            }
        }
    }

    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (ArrayList<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[V];
        int count = 0;

        // Count connected components
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(adj, visited, i);
                count++;
            }
        }

        return count;
    }
}
