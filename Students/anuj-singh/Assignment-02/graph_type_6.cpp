// Graph type 6: Undirected, Weighted, Acyclic
// Example: Weighted tree (cable network)
// Offices joined with no loop; weight = cable length.
//
// Direction: every edge can be used both ways.
// Weight: each edge stores a number.
// Cycle: the sample has no cycle. Keep it that way when entering edges.
//
// Sample input (vertices edges, then one edge per line):
//   5 4
//   0 1 4
//   0 2 8
//   1 3 3
//   1 4 6

#include <iostream>
#include <utility>
#include <vector>
using namespace std;

int main() {
    int vertexCount, edgeCount;
    cout << "Vertices and edges: ";
    cin >> vertexCount >> edgeCount;

    vector<vector<pair<int, int>>> graph(vertexCount);

    cout << "Enter each edge as: u v weight" << endl;
    while (edgeCount--) {
        int u, v, cost;
        cin >> u >> v >> cost;
        graph[u].push_back({v, cost});
        graph[v].push_back({u, cost});
    }

    cout << "Weighted tree (cable network) (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (const auto& link : graph[node]) {
            cout << " [" << link.first << ", " << link.second << "]";
        }
        cout << endl;
    }
    return 0;
}
