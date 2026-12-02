import java.util.*;

public class gfg_connected_components {

    static class Solution {

        void dfs(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, ArrayList<Integer> comp) {
            visited[u] = true;
            comp.add(u);
            for (int v : adj.get(u)) {
                if (!visited[v]) {
                    dfs(v, adj, visited, comp);
                }
            }
        }

        public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
            for (int[] e : edges) {
                adj.get(e[0]).add(e[1]);
                adj.get(e[1]).add(e[0]);
            }

            boolean[] visited = new boolean[V];
            ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    ArrayList<Integer> comp = new ArrayList<>();
                    dfs(i, adj, visited, comp);
                    Collections.sort(comp);
                    ans.add(comp);
                }
            }
            return ans;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt();
        int E = sc.nextInt();
        int[][] edges = new int[E][2];
        for (int i = 0; i < E; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        Solution obj = new Solution();
        ArrayList<ArrayList<Integer>> res = obj.getComponents(V, edges);
        System.out.println("Number of components: " + res.size());
        for (ArrayList<Integer> comp : res) {
            for (int x : comp) System.out.print(x + " ");
            System.out.println();
        }
    }
}
