#include <algorithm>
#include <iostream>
#include <string>
#include <vector>
using namespace std;

int fewestMoves(int value, vector<int> &cache) {
    if (value == 0) return 0;
    if (cache[value] != 0) return cache[value];

    int answer = value;
    for (char symbol : to_string(value)) {
        if (symbol == '0') continue;
        answer = min(answer, fewestMoves(value - (symbol - '0'), cache) + 1);
    }
    return cache[value] = answer;
}

int main() {
    int n;
    cin >> n;
    vector<int> cache(n + 1, 0);

    for (int small = 500; small < n; small += 500) fewestMoves(small, cache);

    cout << fewestMoves(n, cache) << '\n';
}
