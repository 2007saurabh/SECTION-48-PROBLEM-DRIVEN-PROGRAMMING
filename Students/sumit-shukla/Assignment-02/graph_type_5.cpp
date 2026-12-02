#include <bits/stdc++.h>
using namespace std;

int main() {
    int n = 3;
    vector<pair<int, int>> adj[3];

    adj[0].push_back({1, 10});
    adj[1].push_back({0, 10});

    adj[1].push_back({2, 20});
    adj[2].push_back({1, 20});

    adj[2].push_back({0, 30});
    adj[0].push_back({2, 30});

    for (int i = 0; i < n; i++) {
        cout << i << ": ";
        for (auto x : adj[i]) {
            cout << "(" << x.first << "," << x.second << ") ";
        }
        cout << endl;
    }

    return 0;
}
