#include <iostream>
#include <vector>
using namespace std;

class DiceCounter {
    static const long long LIMIT = 1000000007LL;
    int target;
    vector<long long> saved;

public:
    explicit DiceCounter(int n) : target(n), saved(n + 1, -1) {
        saved[n] = 1;
    }

    long long countFrom(int sum) {
        long long &result = saved[sum];
        if (result >= 0) return result;

        long long running = 0;
        for (int face = 1; face <= 6; ++face) {
            if (sum + face > target) break;
            running += countFrom(sum + face);
        }
        return result = running % LIMIT;
    }

    long long solve() {
        for (int start = target - 1000; start > 0; start -= 1000) countFrom(start);
        return countFrom(0);
    }
};

int main() {
    int n;
    cin >> n;
    DiceCounter counter(n);
    cout << counter.solve() << '\n';
}
