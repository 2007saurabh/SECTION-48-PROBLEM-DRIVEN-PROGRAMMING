class Solution {
    void dfs(int start, ArrayList<ArrayList<Integer>> adj, boolean[] visited){
        visited[start] = true;
        
        for(int neighbour : adj.get(start)){
            if(!visited[neighbour]){
                dfs(neighbour, adj, visited);
            }
        }
    }
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        // code here
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        
        for(int i =0; i < V; i++){
            adj.add(new ArrayList<>());
        }
        
        for(ArrayList<Integer> edge : edges){
            int u = edge.get(0);
            int v = edge.get(1);
            
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        boolean[] visited = new boolean[V];
        int count = 0;
        
        //Find connected components
        for(int i =0; i < V; i++){
            if(!visited[i]){
                count++;
                dfs(i, adj, visited);
            }
        }
        return count;
    }
}
