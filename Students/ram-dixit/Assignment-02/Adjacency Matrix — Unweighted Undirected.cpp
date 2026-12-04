
#include <iostream>
#include <vector>
using namespace std;

int main() {
    int V, E;
    cin >> V >> E;
    if (V <= 0 || E < 0) return 0;
    vector<vector<int>> edge(E, vector<int>(2));
    for (int i = 0; i < E; i++) {
        cin >> edge[i][0] >> edge[i][1];
    }
    vector<vector<int>> adj(V + 1, vector<int>(V + 1, 0));
    for (int i = 0; i < E; i++) {
        int u = edge[i][0];
        int v = edge[i][1];
        if (u >= 0 && u <= V && v >= 0 && v <= V) {
            adj[u][v] = 1;
            adj[v][u] = 1;
        }
    }
    for (int i = 1; i <= V; i++) {
        for (int j = 1; j <= V; j++) {
            cout << adj[i][j] << " ";
        }
        cout << "\n";
    }
    return 0;
}
