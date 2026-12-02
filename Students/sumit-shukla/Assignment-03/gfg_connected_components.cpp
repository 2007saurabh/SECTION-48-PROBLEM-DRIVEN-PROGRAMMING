class Solution {
public:
    void dfs(int node, vector<vector<int>>& adj, vector<int>& vis) {
        vis[node] = 1;

        for (int x : adj[node]) {
            if (!vis[x]) {
                dfs(x, adj, vis);
            }
        }
    }
    int findNumberOfComponent(int V, vector<vector<int>>& edges) {
        vector<vector<int>> adj(V);

        for (auto e : edges) {
            adj[e[0]].push_back(e[1]);
            adj[e[1]].push_back(e[0]);
        }

        vector<int> vis(V, 0);
        int count = 0;

        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                count++;
                dfs(i, adj, vis);
            }
        }
        return count;
    }
};
