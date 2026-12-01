#include <iostream>
#include <vector>
using namespace std;

int main() {
    const int LIMIT = 1000000007;
    int n;
    cin >> n;

    vector<int> table(n + 1, 0);
    table[0] = 1;

    for (int sum = 0; sum < n; ++sum) {
        for (int next = sum + 1; next <= n && next <= sum + 6; ++next) {
            table[next] += table[sum];
            if (table[next] >= LIMIT) table[next] -= LIMIT;
        }
    }

    cout << table.back() << '\n';
}
