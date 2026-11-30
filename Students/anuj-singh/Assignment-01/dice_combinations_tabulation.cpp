#include <iostream>
#include <vector>
using namespace std;

int main() {
    const int MOD = 1000000007;
    int n;
    cin >> n;

    vector<int> dp(n + 1, 0);
    dp[0] = 1;

    for (int s = 1; s <= n; s++) {
        for (int die = 1; die <= 6 && die <= s; die++) {
            dp[s] = (dp[s] + dp[s - die]) % MOD;
        }
    }

    cout << dp[n] << endl;
    return 0;
}
