#include <iostream>
#include <vector>
using namespace std;

class Solution {
    void explore(int node, const vector<vector<int>>& adj, vector<bool>& seen, vector<int>& order) {
        seen[node] = true;
        order.push_back(node);
        for (int next : adj[node]) {
            if (!seen[next]) explore(next, adj, seen, order);
        }
    }

public:
    vector<int> dfs(vector<vector<int>>& adj) {
        vector<int> order;
        if (adj.empty()) return order;
        vector<bool> seen(adj.size(), false);
        explore(0, adj, seen, order);
        return order;
    }
};

int main() {
    int v, e;
    cin >> v >> e;
    vector<vector<int>> adj(v);
    for (int i = 0; i < e; i++) {
        int a, b;
        cin >> a >> b;
        adj[a].push_back(b);
        adj[b].push_back(a);
    }
    for (int node : Solution().dfs(adj)) cout << node << " ";
    cout << endl;
    return 0;
}
