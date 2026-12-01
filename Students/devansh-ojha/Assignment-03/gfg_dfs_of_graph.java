import java.util.*;

public class gfg_dfs_of_graph {

    static class Solution {

        void dfsHelper(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, ArrayList<Integer> res) {
            visited[u] = true;
            res.add(u);
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    dfsHelper(v, adj, visited, res);
                }
            }
        }

        public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
            int V = adj.size();
            boolean[] visited = new boolean[V];
            ArrayList<Integer> res = new ArrayList<>();
            if (V > 0) dfsHelper(0, adj, visited, res);
            return res;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt();
        int E = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        Solution obj = new Solution();
        ArrayList<Integer> res = obj.dfs(adj);
        for (int x : res) System.out.print(x + " ");
        System.out.println();
    }
}
