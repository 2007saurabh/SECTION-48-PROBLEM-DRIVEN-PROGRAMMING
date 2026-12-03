
#include <bits/stdc++.h>
using namespace std;

/*
    Problem: Dice Combinations

    Greedy Approach:
    Always select the largest possible dice value.

    Available dice values: 1, 2, 3, 4, 5, 6.

    Example:
    Input: 14

    Greedy selection:
    14 -> 8 -> 2 -> 0

    Selected dice:
    6, 6, 2

    This gives only ONE representation.

    Actual CSES answer for n = 14 is the
    total number of ordered combinations.

    Therefore, this greedy approach does not
    solve the original counting problem.
*/

int main() {

    int n;

    // Read the target sum.
    cin >> n;

    // Store the selected dice values.
    vector<int> dice;

    // Continue until the remaining sum becomes zero.
    while (n > 0) {

        // Select the largest possible dice value.
        int choice = min(n, 6);

        // Store the selected value.
        dice.push_back(choice);

        // Reduce the remaining sum.
        n = n - choice;
    }

    // Print the selected sequence.
    cout << "Greedy selected sequence: ";

    for (int x : dice) {
        cout << x << " ";
    }

    cout << endl;

    // Explain the limitation of greedy.
    cout << "This is only one representation, ";
    cout << "not the total number of combinations.";

    return 0;
}

/*
    Sample Input:
    14

    Sample Output:
    Greedy selected sequence: 6 6 2

    Time Complexity: O(n)
    Space Complexity: O(n)

    Greedy Limitation:
    It cannot count all possible ordered combinations.
*/
