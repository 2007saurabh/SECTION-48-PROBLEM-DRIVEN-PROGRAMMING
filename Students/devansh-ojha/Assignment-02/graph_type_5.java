import java.util.ArrayList;

public class graph_type_5 {

    static String[] names = {"Delhi", "Agra", "Kanpur", "Lucknow", "Jaipur"};
    static ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
    static boolean[] visited;

    static void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
        adj.get(v).add(new int[]{u, w});
        System.out.println(names[u] + " -- " + names[v] + " (" + w + ")");
    }

    static boolean dfs(int u, int parent) {
        visited[u] = true;
        for (int[] e : adj.get(u)) {
            int v = e[0];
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

        System.out.println("Undirected, Weighted, Cyclic graph");
        addEdge(0, 1, 233);
        addEdge(1, 2, 285);
        addEdge(2, 3, 90);
        addEdge(3, 0, 555);
        addEdge(0, 4, 281);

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
