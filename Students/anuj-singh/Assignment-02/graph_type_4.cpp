// Graph type 4: Directed, Unweighted, Acyclic
// Example: Build dependencies
// Edge u -> v means module u must be built before module v.
//
// Direction: every edge goes one way only.
// Weight: edges carry no value.
// Cycle: the sample has no directed cycle. Keep it that way when entering edges.
//
// Sample input (vertices edges, then one edge per line):
//   5 4
//   0 2
//   1 2
//   2 3
//   2 4

#include <iostream>
#include <vector>
using namespace std;

int main() {
    int vertexCount, edgeCount;
    cout << "Vertices and edges: ";
    cin >> vertexCount >> edgeCount;

    vector<vector<int>> graph(vertexCount);

    cout << "Enter each edge as: from to" << endl;
    while (edgeCount--) {
        int from, to;
        cin >> from >> to;
        graph[from].push_back(to);
    }

    cout << "Build dependencies (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (int next : graph[node]) {
            cout << ' ' << next;
        }
        cout << endl;
    }
    return 0;
}
