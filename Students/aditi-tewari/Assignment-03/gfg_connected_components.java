import java.util.ArrayList;

public class gfg_connected_components {
    // DFS visits all vertices in one undirected component at a time.
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adjacency = new ArrayList<>();

        for (int vertex = 0; vertex < V; vertex++) {
            adjacency.add(new ArrayList<>());
        }
        for (ArrayList<Integer> edge : edges) {
            int first = edge.get(0);
            int second = edge.get(1);
            adjacency.get(first).add(second);
            adjacency.get(second).add(first);
        }

        boolean[] visited = new boolean[V];
        int componentCount = 0;

        for (int vertex = 0; vertex < V; vertex++) {
            if (!visited[vertex]) {
                visit(vertex, adjacency, visited);
                componentCount++;
            }
        }
        return componentCount;
    }

    private void visit(int vertex, ArrayList<ArrayList<Integer>> adjacency,
                       boolean[] visited) {
        visited[vertex] = true;
        for (int neighbor : adjacency.get(vertex)) {
            if (!visited[neighbor]) {
                visit(neighbor, adjacency, visited);
            }
        }
    }
}
