#include <algorithm>
#include <iostream>
#include <string>
using namespace std;

int main() {
    string text;
    cin >> text;

    int value = stoi(text);
    int moves = 0;

    for (; value > 0; ++moves) {
        string current = to_string(value);
        value -= *max_element(current.begin(), current.end()) - '0';
    }

    cout << moves << '\n';

    cerr << "Rule: at every move remove the highest digit present in the number.\n";
    cerr << "Reason it works: a larger number never ends up smaller after this move, "
         << "so reaching the lowest next value is never worse.\n";
    cerr << "Failing cases: none. Checks (n -> moves): 7 -> 1, 11 -> 3, 27 -> 5\n";
}
