
#include <bits/stdc++.h>
using namespace std;

const int MOD = 1e9 + 7;
int dp[1000001];

int solve(int n) {
    if (n == 0)
        return 1;

    if (dp[n] != -1)
        return dp[n];

    dp[n] = 0;

    for (int i = 1; i <= 6; i++) {
        if (n >= i) {
            dp[n] = (dp[n] + solve(n - i)) % MOD;
        }
    }

    return dp[n];
}

int main() {
    int n;
    cin >> n;

    memset(dp, -1, sizeof(dp));

    cout << solve(n);
    return 0;
}
