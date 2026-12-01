import java.util.ArrayList;

public class graph_type_7 {

    static String[] names = {"Riya", "Aman", "Kabir", "Neha", "Zoya"};
    static ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    static boolean[] visited;

    static void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
        System.out.println(names[u] + " -- " + names[v]);
    }

    static boolean dfs(int u, int parent) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfs(v, u)) return true;
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int n = names.length;
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        System.out.println("Undirected, Unweighted, Cyclic graph");
        addEdge(0, 1);
        addEdge(1, 2);
        addEdge(2, 0);
        addEdge(2, 3);
        addEdge(3, 4);

        visited = new boolean[n];
        boolean cycle = false;
        for (int i = 0; i < n; i++) {
            if (!visited[i] && dfs(i, -1)) {
                cycle = true;
                break;
            }
        }
        System.out.println("Cycle present: " + cycle);
    }
}
