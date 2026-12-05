
#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;

    vector<int> dp(n + 1, INT_MAX);
    dp[0] = 0;
    for (int i = 1; i <= n; i++) {
        int tmp = i;
        while (tmp > 0) {
            int digit = tmp % 10;
            if (digit > 0) {
                dp[i] = min(dp[i], 1 + dp[i - digit]);
            }
            tmp /= 10;
        }
    }
    cout << dp[n];
    return 0;
}
