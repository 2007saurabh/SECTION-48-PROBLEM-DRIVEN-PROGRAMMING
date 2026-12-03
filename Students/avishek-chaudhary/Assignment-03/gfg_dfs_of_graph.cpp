#include <bits/stdc++.h>
using namespace std;

// GFG: DFS of Graph - recursive DFS from vertex 0.
// Input: V E, then E undirected edges (u v), vertices 0..V-1.
// Example: 5 4 / 0 1 / 0 2 / 1 3 / 1 4. Output: 0 1 3 4 2.

class Solution {
    void visit(int u, vector<vector<int>>& adj, vector<bool>& seen,
               vector<int>& order) {
        seen[u] = true;
        order.push_back(u);
        // Visit neighbours in the order stored in the adjacency list.
        for (int v : adj[u])
            if (!seen[v]) visit(v, adj, seen, order);
    }
public:
    vector<int> dfs(vector<vector<int>>& adj) {
        vector<int> order;
        vector<bool> seen(adj.size(), false);
        if (!adj.empty()) visit(0, adj, seen, order);
        return order;
    }
};

int main() {
    int V, E; cin >> V >> E;
    vector<vector<int>> adj(V);
    for (int i = 0; i < E; i++) {
        int u, v; cin >> u >> v;
        adj[u].push_back(v);
        adj[v].push_back(u); // Undirected edge.
    }
    Solution sol;
    for (int x : sol.dfs(adj)) cout << x << " ";
    cout << '\n';
    return 0;
}

// Note: DFS from 0 returns only vertices reachable from 0.
// Time: O(V+E); Space: O(V) for visited, result and recursion stack.