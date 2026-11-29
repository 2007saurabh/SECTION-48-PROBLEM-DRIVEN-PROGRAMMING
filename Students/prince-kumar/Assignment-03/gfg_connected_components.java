import java.util.*;

public class gfg_connected_components {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();
        int[][] edges = new int[e][2];
        for (int i = 0; i < e; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        ArrayList<ArrayList<Integer>> res = new Solution().getComponents(v, edges);
        for (ArrayList<Integer> comp : res) {
            for (int x : comp) System.out.print(x + " ");
            System.out.println();
        }
        System.out.println("Number of components: " + res.size());
        sc.close();
    }
}

class Solution {
    void dfs(int u, ArrayList<ArrayList<Integer>> adj, boolean[] vis, ArrayList<Integer> comp) {
        vis[u] = true;
        comp.add(u);
        for (int v : adj.get(u)) {
            if (!vis[v]) dfs(v, adj, vis, comp);
        }
    }

    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] vis = new boolean[V];
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                ArrayList<Integer> comp = new ArrayList<>();
                dfs(i, adj, vis, comp);
                res.add(comp);
            }
        }
        return res;
    }
}
