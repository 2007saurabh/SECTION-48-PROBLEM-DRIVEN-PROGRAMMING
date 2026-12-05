#include <bits/stdc++.h>
using namespace std;

int dp[1000001];

int solve(int n) {
    if (n == 0) return 0;

    if (dp[n] != -1) return dp[n];

    int temp = n;
    int ans = INT_MAX;

    while (temp > 0) {
        int digit = temp % 10;

        if (digit != 0) {
            ans = min(ans, 1 + solve(n - digit));
        }

        temp /= 10;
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
