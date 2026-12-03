
#include <bits/stdc++.h>
using namespace std;

int main() {

    int n;

    // Read the input number.
    cin >> n;

    // Count the number of operations.
    int steps = 0;

    /*
        Greedy Choice Rule:

        Always select the smallest non-zero
        digit from the current number.

        Example:
        n = 12

        Digits are 1 and 2.
        Select 1 because it is smaller.
    */

    while (n > 0) {

        int temp = n;

        // Initially assume the smallest digit is 9.
        int smallest = 9;

        // Extract digits one by one.
        while (temp > 0) {

            // Get the last digit.
            int digit = temp % 10;

            // Ignore zero digits.
            if (digit != 0) {

                // Find the smallest non-zero digit.
                smallest = min(smallest, digit);
            }

            // Remove the last digit.
            temp = temp / 10;
        }

        // Subtract the selected digit.
        n = n - smallest;

        // Increase the operation count.
        steps++;

    }

    // Print the greedy result.
    cout << "Greedy minimum estimate: " << steps << endl;

    return 0;
}

/*
    Sample Input:
    12

    Sample Output:
    Greedy minimum estimate: 4

    Greedy execution:

    12 - 1 = 11
    11 - 1 = 10
    10 - 1 = 9
     9 - 9 = 0

    Total greedy operations = 4.

    But the optimal solution is:

    12 - 2 = 10
    10 - 1 = 9
     9 - 9 = 0

    Optimal operations = 3.

    Therefore, greedy fails for this example.

    Time Complexity: O(k * d)
    k = number of greedy operations
    d = number of digits examined per operation.

    Auxiliary Space Complexity: O(1)
*/
