#include <bits/stdc++.h>
using namespace std;

// LeetCode: Number of Enclaves using DFS.
// Land = 1, water = 0. Four-direction movement.
// Input: rows cols, then the grid.
// Example:
// 4 4
// 0 0 0 0
// 1 0 1 0
// 0 1 1 0
// 0 0 0 0
// Output: 3

class Solution {
    void dfs(int r, int c, vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        grid[r][c] = 0; // Mark boundary-connected land as visited.
        int dr[] = {-1,1,0,0}, dc[] = {0,0,-1,1};
        for (int k = 0; k < 4; k++) {
            int nr = r + dr[k], nc = c + dc[k];
            if (nr >= 0 && nr < m && nc >= 0 && nc < n &&
                grid[nr][nc] == 1)
                dfs(nr, nc, grid);
        }
    }
public:
    int numEnclaves(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();

        // Run DFS from all boundary land cells.
        for (int r = 0; r < m; r++) {
            if (grid[r][0] == 1) dfs(r, 0, grid);
            if (n > 1 && grid[r][n-1] == 1) dfs(r, n-1, grid);
        }
        for (int c = 0; c < n; c++) {
            if (grid[0][c] == 1) dfs(0, c, grid);
            if (m > 1 && grid[m-1][c] == 1) dfs(m-1, c, grid);
        }

        // Count land cells not reached by any boundary DFS.
        int answer = 0;
        for (const auto& row : grid)
            for (int cell : row)
                if (cell == 1) answer++;
        return answer;
    }
};

int main() {
    int rows, cols; cin >> rows >> cols;
    vector<vector<int>> grid(rows, vector<int>(cols));
    for (int r = 0; r < rows; r++)
        for (int c = 0; c < cols; c++) cin >> grid[r][c];
    Solution sol;
    cout << sol.numEnclaves(grid) << '\n';
    return 0;
}

// Time: O(rows*cols); Space: O(rows*cols) worst-case DFS recursion stack.