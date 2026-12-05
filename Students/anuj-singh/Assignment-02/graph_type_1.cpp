// Graph type 1: Directed, Weighted, Cyclic
// Example: Weighted state machine
// States of a traffic signal; weight = seconds before the change.
//
// Direction: every edge goes one way only.
// Weight: each edge stores a number.
// Cycle: the sample contains the cycle 0 -> 1 -> 2 -> 0.
//
// Sample input (vertices edges, then one edge per line):
//   3 3
//   0 1 30
//   1 2 5
//   2 0 45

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

    cout << "Weighted state machine (adjacency list)" << endl;
    for (int node = 0; node < vertexCount; node++) {
        cout << node << ":";
        for (const auto& link : graph[node]) {
            cout << " [" << link.first << ", " << link.second << "]";
        }
        cout << endl;
    }
    return 0;
}
