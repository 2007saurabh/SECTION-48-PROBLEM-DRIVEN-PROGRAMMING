// GeeksforGeeks - Find the number of islands (BFS)
// Land cells are 'L', water cells are 'W'. Cells touching in any of the
// 8 directions (including diagonals) belong to the same island.
// Every unvisited land cell starts a new island, and BFS visits the rest of it.
// Time: O(rows * cols), Space: O(rows * cols)

#include <queue>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    int countIslands(vector<vector<char>>& grid) {
        int rows = grid.size();
        if (rows == 0) return 0;
        int cols = grid[0].size();

        vector<vector<bool>> seen(rows, vector<bool>(cols, false));
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != 'L' || seen[r][c]) continue;

                islands++;
                queue<pair<int, int>> line;
                line.push({r, c});
                seen[r][c] = true;

                while (!line.empty()) {
                    pair<int, int> cell = line.front();
                    line.pop();
                    for (int dr = -1; dr <= 1; dr++) {
                        for (int dc = -1; dc <= 1; dc++) {
                            int nr = cell.first + dr;
                            int nc = cell.second + dc;
                            if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
                            if (grid[nr][nc] == 'L' && !seen[nr][nc]) {
                                seen[nr][nc] = true;
                                line.push({nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }
};
