#include <bits/stdc++.h>
using namespace std;

// LeetCode: Number of Islands - DFS (4-directional).
// Input: rows cols, then rows strings of 0/1.
// Example: 4 5 followed by 11110, 11010, 11000, 00000. Output: 1.

class Solution {
    void dfs(int r, int c, vector<vector<char>>& g) {
        int m = g.size(), n = g[0].size();
        g[r][c] = '0'; // Mark land as visited.
        int dr[] = {-1, 1, 0, 0}, dc[] = {0, 0, -1, 1};
        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k], nc = c + dc[k];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n && g[nr][nc] == '1')
                dfs(nr, nc, g);
        }
    }
public:
    int numIslands(vector<vector<char>>& grid) {
        if (grid.empty() || grid[0].empty()) return 0;
        int m = grid.size(), n = grid[0].size(), count = 0;
        for (int r = 0; r < m; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == '1') {
                    count++;             // A new island begins here.
                    dfs(r, c, grid);     // Visit its complete connected region.
                }
        return count;
    }
};

int main() {
    int rows, cols; cin >> rows >> cols;
    vector<vector<char>> grid(rows, vector<char>(cols));
    for (int r = 0; r < rows; r++) {
        string s; cin >> s;
        for (int c = 0; c < cols; c++) grid[r][c] = s[c];
    }
    Solution sol;
    cout << sol.numIslands(grid) << '\n';
    return 0;
}

// Example input:
// 4 5
// 11110
// 11010
// 11000
// 00000
// Output: 1
// Time: O(rows*cols); Space: O(rows*cols) worst-case recursion stack.