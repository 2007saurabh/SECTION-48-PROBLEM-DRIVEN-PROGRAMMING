#include <algorithm>
#include <iostream>
using namespace std;

int main() {
    int n;
    cin >> n;

    int remaining = n;
    while (remaining > 0) {
        int die = min(6, remaining);
        remaining -= die;
    }

    cout << 1 << endl;
    cerr << "Choice rule: always take the largest die (max 6) that fits.\n";
    cerr << "This greedy is NOT correct: it builds only one way, but all ways must be counted.\n";
    cerr << "Tests (n: greedy vs correct) 1: 1 vs 1, 2: 1 vs 2, 3: 1 vs 4, 4: 1 vs 8, 7: 1 vs 63.\n";
    cerr << "It fails for every n >= 2. Use the DP solutions for the correct answer.\n";
    return 0;
}
