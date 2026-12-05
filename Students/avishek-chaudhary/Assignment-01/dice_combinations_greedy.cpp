
#include <bits/stdc++.h>
using namespace std;



int main() {
    int n;
    cin >> n;

    vector<int> dice;

    while (n > 0) {
        int choice = min(n, 6);

        dice.push_back(choice);
        n -= choice;
    }

    cout << "Greedy selected sequence: ";

    for (int x : dice) {
        cout << x << " ";
    }

    cout << "\nThis is NOT the total number of combinations.\n";

    return 0;
}

