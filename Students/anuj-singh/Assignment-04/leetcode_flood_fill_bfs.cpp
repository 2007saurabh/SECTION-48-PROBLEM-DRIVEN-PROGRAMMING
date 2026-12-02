// LeetCode 733 - Flood Fill (BFS)
// Starting at (sr, sc), repaint every cell that is connected (up, down,
// left, right) and has the same original colour.
// If the new colour equals the original one, nothing changes, and returning
// early also prevents an endless loop.
// Time: O(rows * cols), Space: O(rows * cols)

#include <queue>
#include <utility>
#include <vector>
using namespace std;

class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if (original == color) return image;

        int rows = image.size();
        int cols = image[0].size();
        const int steps[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        queue<pair<int, int>> pending;
        image[sr][sc] = color;
        pending.push({sr, sc});

        while (!pending.empty()) {
            int r = pending.front().first;
            int c = pending.front().second;
            pending.pop();

            for (const auto& step : steps) {
                int nr = r + step[0];
                int nc = c + step[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                    image[nr][nc] == original) {
                    image[nr][nc] = color;
                    pending.push({nr, nc});
                }
            }
        }
        return image;
    }
};
