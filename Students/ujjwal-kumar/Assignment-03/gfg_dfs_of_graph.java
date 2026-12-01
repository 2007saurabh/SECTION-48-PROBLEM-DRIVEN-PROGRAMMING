class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        
        boolean[] vis = new boolean[V];
        ArrayList<Integer> result = new ArrayList<>();
        
        dfs(0, result, adj, vis);
        
        return result;
    }
    void dfs(int start, ArrayList<Integer> result, ArrayList<ArrayList<Integer>> adj, boolean[] vis){
        vis[start] = true;
        result.add(start);
        
        for(int neigh : adj.get(start)){
            if(vis[neigh] == false){
                dfs(neigh, result, adj, vis);
            }
        }
        
    }
}
