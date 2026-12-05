#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;

    int count = 0;
    while (n > 0) {
        int temp = n;
        int largest = 0;

        while (temp > 0) {
            int digit = temp % 10;

            if (digit > largest) {
                largest = digit;
            }

            temp /= 10;
        }

        n -= largest;
        count++;
    }

    cout << count << endl;

    return 0;
}
