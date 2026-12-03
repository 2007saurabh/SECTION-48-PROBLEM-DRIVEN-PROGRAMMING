
#include <bits/stdc++.h>
using namespace std;

int main() {
    int n = 4;
    vector<pair<int, int>> adj[4];

    adj[0].push_back({1, 2});
    adj[0].push_back({2, 4});
    adj[1].push_back({3, 3});
    adj[2].push_back({3, 1});

    for (int i = 0; i < n; i++) {
        cout << i << ": ";
        for (auto x : adj[i]) {
            cout << "(" << x.first << "," << x.second << ") ";
        }
        cout << endl;
    }

    return 0;
}
