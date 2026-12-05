#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;

    int dice[] = {6, 5, 4, 3, 2, 1};

    int count = 0;

    while (n > 0) {
        for (int i = 0; i < 6; i++) {
            if (dice[i] <= n) {
                n -= dice[i];
                count++;
                break;
            }
        }
    }

    cout << count << endl;

    return 0;
}
