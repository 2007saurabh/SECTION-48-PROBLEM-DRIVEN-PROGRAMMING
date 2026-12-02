import java.util.ArrayList;

public class gfg_dfs_of_graph {
    // The result contains vertices in depth-first traversal order from 0.
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[adj.size()];

        for (int vertex = 0; vertex < adj.size(); vertex++) {
            if (!visited[vertex]) {
                visit(vertex, adj, visited, result);
            }
        }
        return result;
    }

    private void visit(int vertex, ArrayList<ArrayList<Integer>> adj,
                       boolean[] visited, ArrayList<Integer> result) {
        visited[vertex] = true;
        result.add(vertex);

        for (int neighbor : adj.get(vertex)) {
            if (!visited[neighbor]) {
                visit(neighbor, adj, visited, result);
            }
        }
    }
}
