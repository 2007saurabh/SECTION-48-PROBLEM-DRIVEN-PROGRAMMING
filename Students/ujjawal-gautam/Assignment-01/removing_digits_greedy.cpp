#include <algorithm>
#include <climits>
#include <iostream>

using namespace std;

int getMaxDigit(int num)
{
    int highest = INT_MIN;
    int rem = INT_MIN;

    while (num != 0)
    {
        rem = num % 10;
        num /= 10;
        highest = max(rem, highest);
    }

    return highest;
}

int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int value;
    if (cin >> value)
    {
        int steps = 0;

        while (value != 0)
        {
            value -= getMaxDigit(value);
            ++steps;
        }

        cout << steps;
    }

    return 0;
}
