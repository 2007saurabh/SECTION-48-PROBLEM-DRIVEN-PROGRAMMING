// GeeksforGeeks - Connected Components in an Undirected Graph (DFS)
// Give every vertex a component label, then group vertices by label.
// The number of connected components is the size of the returned list.
// Time: O(V + E), Space: O(V + E)

#include <vector>
using namespace std;

class Solution {
public:
    vector<vector<int>> getComponents(int V, vector<vector<int>>& edges) {
        vector<vector<int>> graph(V);
        for (const auto& e : edges) {
            graph[e[0]].push_back(e[1]);
            graph[e[1]].push_back(e[0]);
        }

        vector<int> label(V, -1);
        int count = 0;
        for (int v = 0; v < V; v++) {
            if (label[v] == -1) {
                assignLabel(v, count++, graph, label);
            }
        }

        vector<vector<int>> components(count);
        for (int v = 0; v < V; v++) {
            components[label[v]].push_back(v);
        }
        return components;
    }

private:
    void assignLabel(int node, int id, const vector<vector<int>>& graph,
                     vector<int>& label) {
        label[node] = id;
        for (int next : graph[node]) {
            if (label[next] == -1) {
                assignLabel(next, id, graph, label);
            }
        }
    }
};
