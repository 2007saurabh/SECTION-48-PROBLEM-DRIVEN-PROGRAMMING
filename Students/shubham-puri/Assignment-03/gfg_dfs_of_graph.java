import java.util.*;

public class gfg_dfs_of_graph {

    static void dfs(int s, int[] visit, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> result) {
        visit[s] = 1;
        result.add(s);

        for(int neighbour : adj.get(s)) {
            if(visit[neighbour] == 0) {

                dfs(neighbour, visit, adj, result);
            }
        }
    }

    public static ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        int[] visit = new int[adj.size()];

        dfs(0, visit, adj, result);

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int V = sc.nextInt();
        int E = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        for(int x : dfs(adj)) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}