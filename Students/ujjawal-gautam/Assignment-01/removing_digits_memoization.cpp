#include <algorithm>
#include <climits>
#include <iostream>
#include <string>
#include <vector>

using namespace std;

vector<int> memo;

vector<int> extractDigits(int val, const string& str)
{
    vector<int> digits(str.size());
    int rem = 0;
    int idx = static_cast<int>(str.size()) - 1;

    while (val != 0)
    {
        rem = val % 10;
        val /= 10;
        digits[idx] = rem;
        --idx;
    }

    return digits;
}

int minOperations(int curr)
{
    if (memo[curr] != INT_MAX) return memo[curr];

    string numStr = to_string(curr);
    vector<int> digits = extractDigits(curr, numStr);

    for (int pos = 0; pos < static_cast<int>(numStr.size()); ++pos)
    {
        if (digits[pos] == 0) continue;
        memo[curr] = min(memo[curr], 1 + minOperations(curr - digits[pos]));
    }

    return memo[curr];
}

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int target;
    if (cin >> target)
    {
        memo.assign(target + 1, INT_MAX);
        memo[0] = 0;
        minOperations(target);
        cout << memo[target] << '\n';
    }

    return 0;
}
