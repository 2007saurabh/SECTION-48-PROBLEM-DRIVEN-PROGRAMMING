import java.util.*;

public class gfg_dfs_of_graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < v; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        ArrayList<Integer> res = new Solution().dfs(adj);
        for (int x : res) System.out.print(x + " ");
        System.out.println();
        sc.close();
    }
}

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        
        boolean[] visited = new boolean[adj.size()];
        ArrayList<Integer> res = new ArrayList<>();
        
        dfsTraverse(0, adj, res, visited);
        return res;
    }
    
    void  dfsTraverse(int start, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res, boolean[] visited ){
        visited[start] = true;
        res.add(start);
        
        for(int num : adj.get(start)){
            if(!visited[num]){
                dfsTraverse(num, adj, res, visited);
            }
        }
    }
}
