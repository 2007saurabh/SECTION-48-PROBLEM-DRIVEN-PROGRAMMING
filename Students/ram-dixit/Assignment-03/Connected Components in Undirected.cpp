class Solution {
public:
    void dfs(int start, vector<int> adj[],
             vector<int>& vis, vector<int>& curr) {

        vis[start] = 1;
        curr.push_back(start);
        
        for (int neigh : adj[start]) {
            if (vis[neigh] == 0) {
                dfs(neigh, adj, vis, curr);
            }
        }
    }
    vector<vector<int>> getComponents(int V, vector<vector<int>>& edges) {
        vector<int> adj[V];

        for (auto edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u].push_back(v);
            adj[v].push_back(u);
        }
        vector<int> vis(V, 0);

        vector<vector<int>> final;
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                vector<int> curr;

                dfs(i, adj, vis, curr);
                final.push_back(curr);
            }
        }
        return final;
    }
};
