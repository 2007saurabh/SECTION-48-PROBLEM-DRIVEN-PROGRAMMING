#include <iostream>
#include <vector>
using namespace std;

int main() {
    int V, E;
    cin >> V >> E;

    vector<vector<int>> edge(E, vector<int>(2));
    for (int i = 0; i < E; i++) {
        cin >> edge[i][0] >> edge[i][1];
    }

    vector<vector<int>> adj(V, vector<int>(V, 0));
    for (int i = 0; i < E; i++) {
        int u = edge[i][0];
        int v = edge[i][1];
        adj[u][v] = 1;
        adj[v][u] = 1;
    }

    for (int i = 0; i < V; i++) {
        for (int j = 0; j < V; j++) {
            cout << adj[i][j] << " ";
        }
        cout << "\n";
    }
    return 0;
}
