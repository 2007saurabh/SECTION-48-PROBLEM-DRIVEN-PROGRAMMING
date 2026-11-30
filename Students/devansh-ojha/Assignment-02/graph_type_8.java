import java.util.ArrayList;

public class graph_type_8 {

    static String[] names = {"/", "home", "etc", "student", "notes.txt", "code", "hosts"};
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

        System.out.println("Undirected, Unweighted, Acyclic graph");
        addEdge(0, 1);
        addEdge(0, 2);
        addEdge(1, 3);
        addEdge(3, 4);
        addEdge(3, 5);
        addEdge(2, 6);

        visited = new boolean[n];
        boolean cycle = dfs(0, -1);
        System.out.println("Cycle present: " + cycle);
    }
}
