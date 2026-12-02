// LeetCode 1020 - Number of Enclaves (BFS)
// A land cell is an enclave if it cannot walk off the grid edge.
// Start BFS from every land cell on the border and mark all land reachable
// from it. The land cells left unmarked are the answer.
// Time: O(rows * cols), Space: O(rows * cols)

#include <queue>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    int numEnclaves(vector<vector<int>>& grid) {
        int rows = grid.size();
        int cols = grid[0].size();
        vector<vector<bool>> escapes(rows, vector<bool>(cols, false));
        queue<pair<int, int>> pending;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                bool onBorder = r == 0 || c == 0 || r == rows - 1 || c == cols - 1;
                if (onBorder && grid[r][c] == 1) {
                    escapes[r][c] = true;
                    pending.push({r, c});
                }
            }
        }

        const int steps[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!pending.empty()) {
            pair<int, int> cell = pending.front();
            pending.pop();
            for (const auto& step : steps) {
                int nr = cell.first + step[0];
                int nc = cell.second + step[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                    grid[nr][nc] == 1 && !escapes[nr][nc]) {
                    escapes[nr][nc] = true;
                    pending.push({nr, nc});
                }
            }
        }

        int trapped = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1 && !escapes[r][c]) trapped++;
            }
        }
        return trapped;
    }
};
