// Graph type 5: Undirected, Weighted, Cyclic
// Example: Road network
// Cities joined by two-way roads; weight = distance in km.
//
// Direction: every edge can be used both ways.
// Weight: each edge stores a number.
// Cycle: the sample contains the cycle 0 - 1 - 2 - 3 - 0.
//
// Sample input (vertices edges, then one edge per line):
//   4 4
//   0 1 12
//   1 2 7
//   2 3 9
//   3 0 15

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

    cout << "Road network (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (const auto& link : graph[node]) {
            cout << " [" << link.first << ", " << link.second << "]";
        }
        cout << endl;
    }
    return 0;
}
