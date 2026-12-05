#include <iostream>
#include <vector>

using namespace std;

constexpr long long MODULO = 1e9 + 7;
vector<long long> cache;

long long computeWays(int rem)
{
    if (rem == 0) return 1;

    if (cache[rem] != -1) return cache[rem];

    long long ways = 0;

    for (int face = 1; face <= 6; ++face)
    {
        if (rem - face >= 0)
        {
            ways = (ways + computeWays(rem - face)) % MODULO;
        }
    }

    cache[rem] = ways;
    return cache[rem];
}

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int target;
    if (cin >> target)
    {
        cache.assign(target + 1, -1);
        cout << computeWays(target) << '\n';
    }

    return 0;
}
