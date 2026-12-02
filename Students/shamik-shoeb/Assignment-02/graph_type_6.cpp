#include <iostream>
#include <bits/stdc++.h>
using namespace std;

int main() {
    int v,e,w;
    cout << "num of vertices:";
    cin >> v;
    cout << "num of edges:";
    cin >> e;

    int matrix[v][v];

    for(int i=0;i<v;i++) {
        for(int j=0;j<v;j++) {
            matrix[i][j]=0;
        }
    }
    vector<pair<int,int>> ls[v];
    cout << "edges:\n";
    for(int i=0;i<e;i++) {
        int u,v1;
        cin >> u >> v1 >> w;

        matrix[u][v1]=w;
        matrix[v1][u]=w;

        ls[u].push_back({v1,w});
        ls[v1].push_back({u,w});
    }

    cout << "\nAdjacency matrix:\n";
    for(int i=0;i<v;i++) {
        for(int j=0;j<v;j++) {
            cout << matrix[i][j] << " ";
        }
        cout << endl;
    }
    cout << "\nAdjacency List:\n";
    for(int i=0;i<v;i++) {
        cout << i << " -> ";
        for(int j=0;j<ls[i].size();j++) {
            cout << "(" << ls[i][j].first << "," << ls[i][j].second << ")";
        }
        cout << endl;
    }
    return 0;
}