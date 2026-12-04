#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;
    int step = 0;

    while (n > 0) {
        int tmp = n;
        int maxdigit = 0;

        while (tmp > 0) {
            int digit = tmp % 10;
            maxdigit = max(maxdigit, digit);
            tmp = tmp / 10;
        }
        n = n - maxdigit;
        steps++;
    }
    cout << steps;
    return 0;
}
