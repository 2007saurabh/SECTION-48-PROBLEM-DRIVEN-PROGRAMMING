
#include <bits/stdc++.h>
using namespace std;

int main() {
    int n = 4;
    vector<pair<int, int>> adj[4];

    adj[0].push_back({1, 5});
    adj[1].push_back({0, 5});

    adj[0].push_back({2, 8});
    adj[2].push_back({0, 8});

    adj[1].push_back({3, 6});
    adj[3].push_back({1, 6});

    for (int i = 0; i < n; i++) {
        cout << i << ": ";
        for (auto x : adj[i]) {
            cout << "(" << x.first << "," << x.second << ") ";
        }
        cout << endl;
    }

    return 0;
}
