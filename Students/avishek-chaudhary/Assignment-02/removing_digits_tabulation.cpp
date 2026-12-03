
#include <bits/stdc++.h>
using namespace std;

// Large value representing infinity.
const int INF = 1e9;

int main() {

    int n;

    // Read the input number.
    cin >> n;

    // Create DP array.
    // Initially all values are infinity.
    vector<int> dp(n + 1, INF);

    // Base case:
    // Zero requires zero operations.
    dp[0] = 0;

    // Calculate answers from 1 to n.
    for (int i = 1; i <= n; i++) {

        // Temporary copy of current number.
        int temp = i;

        // Extract each digit.
        while (temp > 0) {

            // Get the last digit.
            int digit = temp % 10;

            // Ignore zero digits.
            if (digit != 0) {

                /*
                    One operation is required
                    to subtract this digit.

                    dp[i - digit] already stores
                    the minimum operations for
                    the remaining number.
                */

                dp[i] = min(dp[i], 1 + dp[i - digit]);
            }

            // Remove the last digit.
            temp = temp / 10;
        }
    }

    // Print the minimum operations.
    cout << dp[n] << endl;

    return 0;
}

/*
    Sample Input:
    12

    Sample Output:
    3

    DP calculation:

    dp[0] = 0
    dp[1] = 1
    dp[2] = 1
    dp[3] = 1
    dp[4] = 1
    dp[5] = 1
    dp[6] = 1
    dp[7] = 1
    dp[8] = 1
    dp[9] = 1
    dp[10] = 2
    dp[11] = 2
    dp[12] = 3

    Therefore, the answer is 3.

    Time Complexity: O(n * log10(n))
    Space Complexity: O(n)
*/
