class Solution {
public:
    void dfs(int node, vector<vector<int>>& adj,
             vector<int>& vis, vector<int>& result) {
        vis[node] = 1;
        result.push_back(node);

        for (int x : adj[node]) {
            if (!vis[x]) {
                dfs(x, adj, vis, result);
            }
        }
    }

    vector<int> dfs(vector<vector<int>>& adj) {
        int n = adj.size();

        vector<int> vis(n, 0);
        vector<int> result;

        dfs(0, adj, vis, result);

        return result;
    }
};
