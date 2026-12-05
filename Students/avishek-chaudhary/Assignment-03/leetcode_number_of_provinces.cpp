#include <bits/stdc++.h>
using namespace std;

// LeetCode: Number of Provinces - DFS on an adjacency matrix.
// Input: n, followed by an n x n 0/1 matrix.
// Example: 3 / 1 1 0 / 1 1 0 / 0 0 1. Output: 2.

class Solution {
    void dfs(int city, vector<vector<int>>& a, vector<bool>& visited) {
        visited[city] = true;
        // Every 1 in this row represents a directly connected city.
        for (int next = 0; next < (int)a.size(); next++)
            if (a[city][next] == 1 && !visited[next])
                dfs(next, a, visited);
    }
public:
    int findCircleNum(vector<vector<int>>& isConnected) {
        int n = isConnected.size(), provinces = 0;
        vector<bool> visited(n, false);
        for (int city = 0; city < n; city++)
            if (!visited[city]) {
                provinces++;             // Start of a new province.
                dfs(city, isConnected, visited);
            }
        return provinces;
    }
};

int main() {
    int n; cin >> n;
    vector<vector<int>> a(n, vector<int>(n));
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++) cin >> a[i][j];
    Solution sol;
    cout << sol.findCircleNum(a) << '\n';
    return 0;
}

// Example input:
// 3
// 1 1 0
// 1 1 0
// 0 0 1
// Output: 2
// Time: O(n^2); Space: O(n) for visited and recursion stack.