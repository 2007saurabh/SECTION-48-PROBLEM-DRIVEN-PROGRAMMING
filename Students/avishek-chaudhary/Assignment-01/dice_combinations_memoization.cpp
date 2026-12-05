
#include <bits/stdc++.h>
using namespace std;

const int MOD = 1e9 + 7;

vector<int> dp;

int solve(int n) {
    if (n == 0) {
        return 1;
    }

    if (n < 0) {
        return 0;
    }

    if (dp[n] != -1) {
        return dp[n];
    }

    long long ways = 0;

    for (int dice = 1; dice <= 6; dice++) {
        ways = (ways + solve(n - dice)) % MOD;
    }

    return dp[n] = ways;
}

int main() {
    int n;
    cin >> n;

    dp.assign(n + 1, -1);

    cout << solve(n) << endl;

    return 0;
}
