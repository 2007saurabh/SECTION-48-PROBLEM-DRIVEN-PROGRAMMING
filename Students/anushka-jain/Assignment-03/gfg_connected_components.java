// GeeksforGeeks - Number of Connected Components (undirected graph)
// Task: given V vertices (0..V-1) and a list of edges, count the connected components.
// Approach: build an adjacency list, then run an iterative DFS from every unvisited
// vertex; each fresh start is one component. Isolated vertices count as components.
// Time: O(V + E), Space: O(V + E).
// Note: if the GfG template uses a different method name, rename countComponents to match.
// Input format for the driver: first line "V E", then E lines "u v".
import java.util.*;

public class gfg_connected_components {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt(), e = sc.nextInt();
        int[][] edges = new int[e][2];
        for (int i = 0; i < e; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        System.out.println(new Solution().countComponents(v, edges));
    }
}

class Solution {
    public int countComponents(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] visited = new boolean[V];
        int components = 0;
        for (int start = 0; start < V; start++) {
            if (!visited[start]) {
                components++;
                Deque<Integer> stack = new ArrayDeque<>();
                stack.push(start);
                visited[start] = true;
                while (!stack.isEmpty()) {
                    int node = stack.pop();
                    for (int next : adj.get(node)) {
                        if (!visited[next]) {
                            visited[next] = true;
                            stack.push(next);
                        }
                    }
                }
            }
        }
        return components;
    }
}
