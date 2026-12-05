#include <iostream>
#include <vector>

using namespace std;

constexpr long long MODULO = 1e9 + 7;
vector<long long> memo;

long long countWays(int rem)
{
    if (rem < 0) return 0;

    if (memo[rem] != -1) return memo[rem];

    if (rem == 0 || rem == 1)
    {
        return memo[rem] = 1;
    }

    long long total = countWays(rem - 1)
                    + countWays(rem - 2)
                    + countWays(rem - 3)
                    + countWays(rem - 4)
                    + countWays(rem - 5)
                    + countWays(rem - 6);

    memo[rem] = total % MODULO;
    return memo[rem];
}

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int target;
    if (cin >> target)
    {
        memo.assign(target + 1, -1);
        cout << countWays(target);
    }

    return 0;
}
