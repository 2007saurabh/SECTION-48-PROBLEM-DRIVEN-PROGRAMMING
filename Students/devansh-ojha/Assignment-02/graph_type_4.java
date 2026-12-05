import java.util.ArrayList;

public class graph_type_4 {

    static String[] names = {"utils", "math", "graph", "libcore", "app"};
    static ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
    static boolean[] visited;
    static boolean[] inPath;

    static boolean dfs(int u) {
        visited[u] = true;
        inPath[u] = true;
        for (int v : adj.get(u)) {
            if (inPath[v]) return true;
            if (!visited[v] && dfs(v)) return true;
        }
        inPath[u] = false;
        return false;
    }

    public static void main(String[] args) {
        int n = names.length;
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(2).add(3);
        adj.get(3).add(4);

        System.out.println("Directed, Unweighted, Acyclic graph");
        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                System.out.println(names[u] + " -> " + names[v]);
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
