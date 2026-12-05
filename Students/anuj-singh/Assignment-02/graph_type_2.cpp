// Graph type 2: Directed, Weighted, Acyclic
// Example: Weighted DAG (task scheduling)
// Tasks of a project; weight = days needed before the next task.
//
// Direction: every edge goes one way only.
// Weight: each edge stores a number.
// Cycle: the sample has no directed cycle. Keep it that way when entering edges.
//
// Sample input (vertices edges, then one edge per line):
//   4 4
//   0 1 3
//   0 2 2
//   1 3 4
//   2 3 6

#include <iostream>
#include <utility>
#include <vector>
using namespace std;

int main() {
    int vertexCount, edgeCount;
    cout << "Vertices and edges: ";
    cin >> vertexCount >> edgeCount;

    vector<vector<pair<int, int>>> graph(vertexCount);

    cout << "Enter each edge as: from to weight" << endl;
    while (edgeCount--) {
        int from, to, cost;
        cin >> from >> to >> cost;
        graph[from].push_back({to, cost});
    }

    cout << "Weighted DAG (task scheduling) (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (const auto& link : graph[node]) {
            cout << " [" << link.first << ", " << link.second << "]";
        }
        cout << endl;
    }
    return 0;
}
