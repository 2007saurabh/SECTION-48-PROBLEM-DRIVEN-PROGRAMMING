#include <algorithm>
#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;
    cin >> n;

    vector<int> dp(n + 1, 1000000000);
    dp[0] = 0;

    for (int x = 1; x <= n; x++) {
        for (int t = x; t > 0; t /= 10) {
            int d = t % 10;
            if (d != 0) dp[x] = min(dp[x], dp[x - d] + 1);
        }
    }

    cout << dp[n] << endl;
    return 0;
}
