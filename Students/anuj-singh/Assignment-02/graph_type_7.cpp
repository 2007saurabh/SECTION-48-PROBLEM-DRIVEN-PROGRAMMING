// Graph type 7: Undirected, Unweighted, Cyclic
// Example: Social friendships
// People as vertices; friendship works both ways.
//
// Direction: every edge can be used both ways.
// Weight: edges carry no value.
// Cycle: the sample contains the cycle 0 - 1 - 2 - 0.
//
// Sample input (vertices edges, then one edge per line):
//   4 4
//   0 1
//   1 2
//   2 0
//   2 3

#include <iostream>
#include <vector>
using namespace std;

int main() {
    int vertexCount, edgeCount;
    cout << "Vertices and edges: ";
    cin >> vertexCount >> edgeCount;

    vector<vector<int>> graph(vertexCount);

    cout << "Enter each edge as: u v" << endl;
    while (edgeCount--) {
        int u, v;
        cin >> u >> v;
        graph[u].push_back(v);
        graph[v].push_back(u);
    }

    cout << "Social friendships (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (int next : graph[node]) {
            cout << ' ' << next;
        }
        cout << endl;
    }
    return 0;
}
