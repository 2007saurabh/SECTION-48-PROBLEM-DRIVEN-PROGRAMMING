
#include <bits/stdc++.h>
using namespace std;

const int MOD = 1000000007;

// dp[i] stores the number of ways to make sum i.
vector<int> dp;

/*
    Recursive function to calculate
    the number of ways to make sum n.
*/

int solve(int n) {

    // Base case:
    // There is one way to make sum zero.
    if (n == 0) {
        return 1;
    }

    // Negative sums are invalid.
    if (n < 0) {
        return 0;
    }

    // If already calculated, return stored answer.
    if (dp[n] != -1) {
        return dp[n];
    }

    // Store the total number of combinations.
    long long ways = 0;

    // Try every possible dice value.
    for (int dice = 1; dice <= 6; dice++) {

        // Reduce the target sum by the dice value.
        ways = (ways + solve(n - dice)) % MOD;
    }

    // Store the answer before returning.
    return dp[n] = ways;
}

int main() {

    int n;

    // Read input.
    cin >> n;

    // Initialize all DP values with -1.
    dp.assign(n + 1, -1);

    // Calculate and print the answer.
    cout << solve(n) << endl;

    return 0;
}

/*
    Sample Input:
    3

    Sample Output:
    4

    Explanation:

    Possible combinations:
    1 + 1 + 1
    1 + 2
    2 + 1
    3

    Total combinations = 4.

    Time Complexity: O(6*n) = O(n)
    Space Complexity: O(n), including recursion stack.
*/
