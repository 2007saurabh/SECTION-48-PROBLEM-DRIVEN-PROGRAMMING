// GeeksforGeeks - DFS of Graph
// Start from vertex 0 and visit neighbours in adjacency-list order.
// An explicit stack stores (vertex, next neighbour position), which gives
// the same order as recursive DFS.
// Time: O(V + E), Space: O(V)

#include <stack>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    vector<int> dfs(vector<vector<int>>& adj) {
        vector<int> result;
        if (adj.empty()) return result;

        vector<bool> visited(adj.size(), false);
        stack<pair<int, size_t>> path;

        visited[0] = true;
        result.push_back(0);
        path.push({0, 0});

        while (!path.empty()) {
            int node = path.top().first;
            size_t index = path.top().second;

            if (index == adj[node].size()) {
                path.pop();
                continue;
            }

            path.top().second++;
            int next = adj[node][index];
            if (!visited[next]) {
                visited[next] = true;
                result.push_back(next);
                path.push({next, 0});
            }
        }
        return result;
    }
};
