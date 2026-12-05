#include <algorithm>
#include <climits>
#include <iostream>
#include <vector>

using namespace std;

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int target;
    if (cin >> target)
    {
        vector<int> minSteps(target + 1, INT_MAX);
        minSteps[0] = 0;

        for (int val = 1; val <= target; ++val)
        {
            int rem = val;

            while (rem > 0)
            {
                int d = rem % 10;
                rem /= 10;

                if (d == 0) continue;

                minSteps[val] = min(minSteps[val], 1 + minSteps[val - d]);
            }
        }

        cout << minSteps[target] << '\n';
    }

    return 0;
}
