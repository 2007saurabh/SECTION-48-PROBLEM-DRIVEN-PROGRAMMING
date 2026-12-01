class Solution {

    void dfs(int start, ArrayList<ArrayList<Integer>> adj, boolean[] visited, ArrayList<Integer> comp) {
        visited[start] = true;
        comp.add(start);
        for (int v : adj.get(start)) {
            if (!visited[v])
                dfs(v, adj, visited, comp);
        }
    }

    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        // code here

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        boolean[] visited = new boolean[V];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                ArrayList<Integer> comp = new ArrayList<>();
                dfs(i, adj, visited, comp);
                result.add(comp);
            }
        }
        return result;

    }
}
