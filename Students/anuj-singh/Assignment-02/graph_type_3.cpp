// Graph type 3: Directed, Unweighted, Cyclic
// Example: Web page links
// Pages that link to each other; links go one way.
//
// Direction: every edge goes one way only.
// Weight: edges carry no value.
// Cycle: the sample contains the cycle 0 -> 1 -> 2 -> 0.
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

    cout << "Enter each edge as: from to" << endl;
    while (edgeCount--) {
        int from, to;
        cin >> from >> to;
        graph[from].push_back(to);
    }

    cout << "Web page links (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (int next : graph[node]) {
            cout << ' ' << next;
        }
        cout << endl;
    }
    return 0;
}
