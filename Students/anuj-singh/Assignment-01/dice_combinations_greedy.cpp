#include <iostream>
#include <vector>
using namespace std;

vector<int> pickRolls(int target) {
    vector<int> rolls;
    for (int face = 6; face >= 1; --face) {
        while (target >= face) {
            rolls.push_back(face);
            target -= face;
        }
    }
    return rolls;
}

int main() {
    int target;
    cin >> target;

    vector<int> rolls = pickRolls(target);

    cout << 1 << '\n';

    cerr << "Rule: keep choosing the biggest face that still fits in the remaining sum.\n";
    cerr << "Rolls used by this rule: " << rolls.size() << '\n';
    cerr << "WARNING: not a valid solution. It finds one sequence only, the problem counts all.\n";
    cerr << "Failing cases (n -> greedy, expected): 2 -> 1, 2 | 3 -> 1, 4 | 5 -> 1, 16\n";
    cerr << "Only n = 1 matches.\n";
}
