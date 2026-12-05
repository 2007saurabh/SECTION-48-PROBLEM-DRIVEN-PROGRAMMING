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

    vector<vector<int>> adj(V);
    for (int i = 0; i < E; i++) {
        int u = edge[i][0];
        int v = edge[i][1];
        adj[u].push_back(v);
        adj[v].push_back(u);
    }

    for (int i = 0; i < V; i++) {
        cout << i << " -> ";
        for (int neighbor : adj[i]) {
            cout << neighbor << " ";
        }
        cout << "\n";
    }
    return 0;
}
