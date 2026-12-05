class Solution {
  public:
    void dfs(int start, vector<int> &result, vector<vector<int>> &adj, vector<int> &visited) {
        visited[start] = 1;
        result.push_back(start);

        for (int neighbor : adj[start]) {
            if (visited[neighbor] == 0) {
                dfs(neighbor, result, adj, visited);
            }
        }
    }

  
    vector<int> dfs(vector<vector<int>>& adj) {
        int n = adj.size();
        vector<int> result;
        vector<int> visited(n, 0);

        dfs(0, result, adj, visited);
        return result;
    }
};
