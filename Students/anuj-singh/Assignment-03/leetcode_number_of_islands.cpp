// LeetCode 200 - Number of Islands (DFS)
// Each unvisited land cell starts a new island; DFS marks all of it.
// Time: O(rows * cols), Space: O(rows * cols)

#include <vector>
using namespace std;

class Solution {
public:
    int numIslands(vector<vector<char>>& grid) {
        int rows = grid.size();
        int cols = grid[0].size();
        vector<vector<bool>> visited(rows, vector<bool>(cols, false));
        int total = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited[r][c]) {
                    total++;
                    spread(r, c, grid, visited);
                }
            }
        }
        return total;
    }

private:
    void spread(int r, int c, const vector<vector<char>>& grid,
                vector<vector<bool>>& visited) {
        visited[r][c] = true;
        const int moves[4][2] = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        for (const auto& move : moves) {
            int nr = r + move[0];
            int nc = c + move[1];
            bool inside = nr >= 0 && nr < (int)grid.size() &&
                          nc >= 0 && nc < (int)grid[0].size();
            if (inside && grid[nr][nc] == '1' && !visited[nr][nc]) {
                spread(nr, nc, grid, visited);
            }
        }
    }
};
