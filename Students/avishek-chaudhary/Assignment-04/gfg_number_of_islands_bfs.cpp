#include <bits/stdc++.h>
using namespace std;

// GFG: Number of Islands using BFS.
// Standard GFG version treats diagonal neighbours as connected (8 directions).
// Input: rows cols, followed by rows*cols values (0 water, 1 land).
// Example:
// 4 5
// 1 1 0 0 0
// 0 1 0 0 1
// 1 0 0 1 1
// 0 0 0 0 0
// Output: 2

class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        if (grid.empty() || grid[0].empty()) return 0;
        int m = grid.size(), n = grid[0].size(), islands = 0;
        int dr[] = {-1,-1,-1,0,0,1,1,1};
        int dc[] = {-1,0,1,-1,1,-1,0,1};
        queue<pair<int,int>> q;

        for (int r = 0; r < m; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == '1') {
                    islands++;
                    grid[r][c] = '0'; // Mark when enqueuing to avoid duplicates.
                    q.push({r,c});

                    while (!q.empty()) {
                        auto [x,y] = q.front(); q.pop();
                        for (int k = 0; k < 8; k++) {
                            int nx = x + dr[k], ny = y + dc[k];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n &&
                                grid[nx][ny] == '1') {
                                grid[nx][ny] = '0';
                                q.push({nx,ny});
                            }
                        }
                    }
                }
        return islands;
    }
};

int main() {
    int rows, cols; cin >> rows >> cols;
    vector<vector<char>> grid(rows, vector<char>(cols));
    for (int r = 0; r < rows; r++)
        for (int c = 0; c < cols; c++) cin >> grid[r][c];
    Solution sol;
    cout << sol.numIslands(grid) << '\n';
    return 0;
}

// Time: O(rows*cols); Space: O(rows*cols) worst-case BFS queue.
// Important: This GFG problem uses 8 directions, unlike LeetCode Number of Islands.