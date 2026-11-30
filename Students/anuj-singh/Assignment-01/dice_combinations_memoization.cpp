#include <iostream>
#include <vector>
using namespace std;

const int MOD = 1000000007;
vector<int> memo;

int ways(int s) {
    if (s == 0) return 1;
    if (memo[s] != -1) return memo[s];

    long long total = 0;
    for (int die = 1; die <= 6 && die <= s; die++) {
        total = (total + ways(s - die)) % MOD;
    }
    return memo[s] = total;
}

int main() {
    int n;
    cin >> n;
    memo.assign(n + 1, -1);

    for (int s = 1000; s < n; s += 1000) ways(s);

    cout << ways(n) << endl;
    return 0;
}
