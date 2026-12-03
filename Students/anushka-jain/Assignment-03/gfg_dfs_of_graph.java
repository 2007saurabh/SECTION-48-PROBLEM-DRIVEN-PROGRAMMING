// GeeksforGeeks - DFS of Graph
// Task: return the DFS traversal of a connected undirected graph starting at vertex 0,
// visiting neighbours in the order they appear in the adjacency list.
// Approach: recursive DFS with a visited array; add a vertex to the result when first reached.
// Time: O(V + E), Space: O(V) for visited array and recursion stack.
// Input format for the driver: first line "V E", then E lines "u v" (undirected edges).
import java.util.*;

public class gfg_dfs_of_graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt(), e = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt(), b = sc.nextInt();
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        ArrayList<Integer> order = new Solution().dfsOfGraph(adj);
        StringBuilder sb = new StringBuilder();
        for (int x : order) sb.append(x).append(' ');
        System.out.println(sb.toString().trim());
    }
}

class Solution {
    public ArrayList<Integer> dfsOfGraph(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] visited = new boolean[adj.size()];
        dfs(0, adj, visited, result);
        return result;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited, ArrayList<Integer> result) {
        visited[node] = true;
        result.add(node);
        for (int next : adj.get(node)) {
            if (!visited[next]) {
                dfs(next, adj, visited, result);
            }
        }
    }
}
