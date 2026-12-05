#include <iostream>
#include <vector>

using namespace std;

constexpr long long MODULO = 1e9 + 7;

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int target;
    if (cin >> target)
    {
        vector<long long> ways(target + 1, 0);
        ways[0] = 1;

        for (int sum = 1; sum <= target; ++sum)
        {
            for (int face = 1; face <= 6; ++face)
            {
                if (sum >= face)
                {
                    ways[sum] = (ways[sum] + ways[sum - face]) % MODULO;
                }
            }
        }

        cout << ways[target] << '\n';
    }

    return 0;
}
