#include <iostream>
#include <vector>
#include <utility>
using namespace std;

int main() {
    int V, E;
    cin >> V >> E;

    vector<vector<int>> edge(E, vector<int>(3));
    for (int i = 0; i < E; i++) {
        cin >> edge[i][0] >> edge[i][1] >> edge[i][2];
    }

    vector<vector<pair<int, int>>> adj(V);
    for (int i = 0; i < E; i++) {
        int u = edge[i][0];
        int v = edge[i][1];
        int w = edge[i][2];
        adj[u].push_back({v, w});
        adj[v].push_back({u, w});
    }

    for (int i = 0; i < V; i++) {
        cout << i << " -> ";
        for (auto p : adj[i]) {
            cout << "(" << p.first << ", w=" << p.second << ") ";
        }
        cout << "\n";
    }
    return 0;
}
