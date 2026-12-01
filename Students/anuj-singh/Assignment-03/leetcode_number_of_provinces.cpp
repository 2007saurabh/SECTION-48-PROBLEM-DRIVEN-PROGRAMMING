#include <iostream>
#include <vector>
using namespace std;

class Solution {
    void visit(int city, const vector<vector<int>>& isConnected, vector<bool>& seen) {
        seen[city] = true;
        for (int next = 0; next < (int)isConnected.size(); next++) {
            if (isConnected[city][next] == 1 && !seen[next]) {
                visit(next, isConnected, seen);
            }
        }
    }

public:
    int findCircleNum(vector<vector<int>>& isConnected) {
        int n = isConnected.size();
        vector<bool> seen(n, false);
        int provinces = 0;
        for (int city = 0; city < n; city++) {
            if (!seen[city]) {
                provinces++;
                visit(city, isConnected, seen);
            }
        }
        return provinces;
    }
};

int main() {
    int n;
    cin >> n;
    vector<vector<int>> isConnected(n, vector<int>(n));
    for (auto& row : isConnected) {
        for (int& value : row) cin >> value;
    }
    cout << Solution().findCircleNum(isConnected) << endl;
    return 0;
}
