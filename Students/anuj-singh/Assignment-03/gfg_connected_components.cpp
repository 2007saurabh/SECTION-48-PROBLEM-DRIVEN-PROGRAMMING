#include <iostream>
#include <stack>
#include <vector>
using namespace std;

class Solution {
public:
    vector<vector<int>> getComponents(int V, vector<vector<int>>& edges) {
        vector<vector<int>> adj(V);
        for (const auto& edge : edges) {
            adj[edge[0]].push_back(edge[1]);
            adj[edge[1]].push_back(edge[0]);
        }

        vector<bool> seen(V, false);
        vector<vector<int>> components;
        for (int start = 0; start < V; start++) {
            if (seen[start]) continue;
            vector<int> group;
            stack<int> pending;
            pending.push(start);
            seen[start] = true;
            while (!pending.empty()) {
                int node = pending.top();
                pending.pop();
                group.push_back(node);
                for (int next : adj[node]) {
                    if (!seen[next]) {
                        seen[next] = true;
                        pending.push(next);
                    }
                }
            }
            components.push_back(group);
        }
        return components;
    }
};

int main() {
    int v, e;
    cin >> v >> e;
    vector<vector<int>> edges(e, vector<int>(2));
    for (auto& edge : edges) cin >> edge[0] >> edge[1];
    vector<vector<int>> components = Solution().getComponents(v, edges);
    cout << components.size() << endl;
    for (const auto& group : components) {
        for (int node : group) cout << node << " ";
        cout << endl;
    }
    return 0;
}
