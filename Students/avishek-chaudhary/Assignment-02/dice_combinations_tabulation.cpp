
#include <bits/stdc++.h>
using namespace std;

const int MOD = 1000000007;

int main() {

    int n;

    // Read the target sum.
    cin >> n;

    // Create a DP array.
    vector<int> dp(n + 1, 0);

    // Base case:
    // One way to make sum zero.
    dp[0] = 1;

    // Calculate answers from 1 to n.
    for (int i = 1; i <= n; i++) {

        // Try every dice value.
        for (int dice = 1; dice <= 6; dice++) {

            // Check whether the previous sum is valid.
            if (i >= dice) {

                // Add the number of ways to make
                // the remaining sum.
                dp[i] = (dp[i] + dp[i - dice]) % MOD;
            }
        }
    }

    // Print the total number of combinations.
    cout << dp[n] << endl;

    return 0;
}

/*
    Sample Input:
    3

    Sample Output:
    4

    DP calculation:

    dp[0] = 1
    dp[1] = 1
    dp[2] = 2
    dp[3] = 4

    Therefore, the answer is 4.

    Time Complexity: O(6*n) = O(n)
    Space Complexity: O(n)
*/
