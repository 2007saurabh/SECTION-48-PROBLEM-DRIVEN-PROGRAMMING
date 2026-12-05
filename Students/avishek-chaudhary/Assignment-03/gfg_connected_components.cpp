#include <bits/stdc++.h>
using namespace std;

// Number of Connected Components - DFS on an undirected graph.
// Input: V E, followed by E edges (u v), vertices 0..V-1.
// Example: 5 3 / 0 1 / 1 2 / 3 4. Output: 2.

class Solution {
    void dfs(int u, const vector<vector<int>>& adj, vector<bool>& seen) {
        seen[u] = true;
        for (int v : adj[u])
            if (!seen[v]) dfs(v, adj, seen);
    }
public:
    int countComponents(int V, vector<vector<int>>& adj) {
        vector<bool> seen(V, false);
        int components = 0;
        for (int u = 0; u < V; u++)
            if (!seen[u]) {
                components++; // This unvisited vertex starts a new component.
                dfs(u, adj, seen);
            }
        return components;
    }
};

int main() {
    int V, E; cin >> V >> E;
    vector<vector<int>> adj(V);
    for (int i = 0; i < E; i++) {
        int u, v; cin >> u >> v;
        adj[u].push_back(v);
        adj[v].push_back(u);
    }
    Solution sol;
    cout << sol.countComponents(V, adj) << '\n';
    return 0;
}

// Example: components are {0,1,2} and {3,4}.
// Time: O(V+E); Space: O(V) for visited and recursion stack.