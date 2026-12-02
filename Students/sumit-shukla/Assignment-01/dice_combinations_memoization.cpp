#include <bits/stdc++.h>
using namespace std;

const int MOD = 1000000007;
long long dp[1000001];

long long solve(int n) {
    if (n == 0) return 1;
    if (n < 0) return 0;

    if (dp[n] != -1) return dp[n];

    long long ans = 0;

    for (int i = 1; i <= 6; i++) {
        ans = (ans + solve(n - i)) % MOD;
    }

    return dp[n] = ans;
}

int main() {
    int n;
    cin >> n;

    memset(dp, -1, sizeof(dp));

    cout << solve(n) << endl;

    return 0;
}
