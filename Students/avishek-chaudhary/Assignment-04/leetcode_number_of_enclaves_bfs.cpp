#include <bits/stdc++.h>
using namespace std;

// LeetCode: Number of Enclaves using BFS.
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
public:
    int numEnclaves(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int dr[] = {-1,1,0,0}, dc[] = {0,0,-1,1};
        queue<pair<int,int>> q;

        // Any land on the boundary can escape, so start BFS there.
        for (int r = 0; r < m; r++) {
            if (grid[r][0] == 1) {
                grid[r][0] = 0; q.push({r,0});
            }
            if (n > 1 && grid[r][n-1] == 1) {
                grid[r][n-1] = 0; q.push({r,n-1});
            }
        }
        for (int c = 0; c < n; c++) {
            if (grid[0][c] == 1) {
                grid[0][c] = 0; q.push({0,c});
            }
            if (m > 1 && grid[m-1][c] == 1) {
                grid[m-1][c] = 0; q.push({m-1,c});
            }
        }

        // Remove all land connected to the boundary.
        while (!q.empty()) {
            auto [r,c] = q.front(); q.pop();
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n &&
                    grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    q.push({nr,nc});
                }
            }
        }

        // Remaining land cells cannot reach the boundary.
        int answer = 0;
        for (auto& row : grid)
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

// Time: O(rows*cols); Space: O(rows*cols) worst-case BFS queue.