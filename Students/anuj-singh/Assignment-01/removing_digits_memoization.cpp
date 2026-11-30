#include <algorithm>
#include <iostream>
#include <vector>
using namespace std;

vector<int> memo;

int steps(int x) {
    if (x == 0) return 0;
    if (memo[x] != -1) return memo[x];

    int best = 1000000000;
    for (int t = x; t > 0; t /= 10) {
        int d = t % 10;
        if (d != 0) best = min(best, 1 + steps(x - d));
    }
    return memo[x] = best;
}

int main() {
    int n;
    cin >> n;
    memo.assign(n + 1, -1);

    for (int x = 1000; x < n; x += 1000) steps(x);

    cout << steps(n) << endl;
    return 0;
}
