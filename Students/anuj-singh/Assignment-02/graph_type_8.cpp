// Graph type 8: Undirected, Unweighted, Acyclic
// Example: File-system hierarchy
// Folder 0 is the root; each edge joins a folder and its child.
//
// Direction: every edge can be used both ways.
// Weight: edges carry no value.
// Cycle: the sample has no cycle. Keep it that way when entering edges.
//
// Sample input (vertices edges, then one edge per line):
//   6 5
//   0 1
//   0 2
//   1 3
//   1 4
//   2 5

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

    cout << "File-system hierarchy (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (int next : graph[node]) {
            cout << ' ' << next;
        }
        cout << endl;
    }
    return 0;
}
