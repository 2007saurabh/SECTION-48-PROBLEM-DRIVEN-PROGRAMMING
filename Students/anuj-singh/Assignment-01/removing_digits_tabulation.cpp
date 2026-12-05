#include <climits>
#include <iostream>
#include <vector>
using namespace std;

int main() {
    int n;
    cin >> n;

    vector<int> moves(n + 1, INT_MAX);
    moves[n] = 0;

    for (int value = n; value > 0; --value) {
        if (moves[value] == INT_MAX) continue;

        int rest = value;
        while (rest > 0) {
            int digit = rest % 10;
            rest /= 10;

            int target = value - digit;
            if (digit > 0 && moves[value] + 1 < moves[target]) {
                moves[target] = moves[value] + 1;
            }
        }
    }

    cout << moves[0] << '\n';
}
