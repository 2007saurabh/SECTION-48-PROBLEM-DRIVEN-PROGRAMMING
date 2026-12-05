// LeetCode 1020 - Number of Enclaves (DFS)
// Same idea as the BFS file: land connected to the border can escape.
// DFS from each border land cell sinks it (sets it to 0); whatever land
// is still 1 afterwards is an enclave.
// Time: O(rows * cols), Space: O(rows * cols) for the recursion stack

#include <vector>
using namespace std;

class Solution {
public:
    int numEnclaves(vector<vector<int>>& grid) {
        int rows = grid.size();
        int cols = grid[0].size();

        for (int r = 0; r < rows; r++) {
            sinkFrom(r, 0, grid);
            sinkFrom(r, cols - 1, grid);
        }
        for (int c = 0; c < cols; c++) {
            sinkFrom(0, c, grid);
            sinkFrom(rows - 1, c, grid);
        }

        int remaining = 0;
        for (const auto& row : grid) {
            for (int cell : row) remaining += cell;
        }
        return remaining;
    }

private:
    void sinkFrom(int r, int c, vector<vector<int>>& grid) {
        if (r < 0 || c < 0 || r >= (int)grid.size() || c >= (int)grid[0].size()) return;
        if (grid[r][c] != 1) return;

        grid[r][c] = 0;
        sinkFrom(r + 1, c, grid);
        sinkFrom(r - 1, c, grid);
        sinkFrom(r, c + 1, grid);
        sinkFrom(r, c - 1, grid);
    }
};
