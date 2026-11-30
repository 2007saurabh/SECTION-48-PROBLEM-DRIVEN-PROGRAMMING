#include <algorithm>
#include <iostream>
using namespace std;

int largestDigit(int x) {
    int best = 0;
    while (x > 0) {
        best = max(best, x % 10);
        x /= 10;
    }
    return best;
}

int main() {
    int n;
    cin >> n;

    int steps = 0;
    while (n > 0) {
        n -= largestDigit(n);
        steps++;
    }

    cout << steps << endl;
    cerr << "Choice rule: subtract the largest digit of the current number.\n";
    cerr << "Correct here: n - largestDigit(n) never decreases as n grows, so by induction "
         << "the optimal step count never decreases and the smallest next number is best.\n";
    cerr << "No failing case exists for this problem. Tests (n: steps) 9: 1, 10: 2, 27: 5.\n";
    return 0;
}
