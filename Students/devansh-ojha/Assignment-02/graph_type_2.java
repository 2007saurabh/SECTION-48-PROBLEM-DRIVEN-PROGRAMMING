import java.util.ArrayList;

public class graph_type_2 {

    static String[] names = {"Design", "Backend", "Frontend", "Testing", "Launch"};
    static ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
    static boolean[] visited;
    static boolean[] inPath;

    static void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[]{v, w});
    }

    static boolean dfs(int u) {
        visited[u] = true;
        inPath[u] = true;
        for (int[] e : adj.get(u)) {
            int v = e[0];
            if (inPath[v]) return true;
            if (!visited[v] && dfs(v)) return true;
        }
        inPath[u] = false;
        return false;
    }

    public static void main(String[] args) {
        int n = names.length;
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        addEdge(0, 1, 3);
        addEdge(0, 2, 3);
        addEdge(1, 3, 5);
        addEdge(2, 3, 4);
        addEdge(3, 4, 2);

        System.out.println("Directed, Weighted, Acyclic graph");
        for (int u = 0; u < n; u++) {
            for (int[] e : adj.get(u)) {
                System.out.println(names[u] + " -> " + names[e[0]] + " (" + e[1] + ")");
            }
        }

        visited = new boolean[n];
        inPath = new boolean[n];
        boolean cycle = false;
        for (int i = 0; i < n; i++) {
            if (!visited[i] && dfs(i)) {
                cycle = true;
                break;
            }
        }
        System.out.println("Cycle present: " + cycle);
    }
}
