class leetcode_number_of_islands {
public:
    int numIslands(vector<vector<char>>& grid) {
        if (grid.empty()) return 0;

        const int rows = static_cast<int>(grid.size());
        const int cols = static_cast<int>(grid[0].size());
        int count = 0;

        for (int r = 0; r < rows; ++r) {
            for (int c = 0; c < cols; ++c) {
                if (grid[r][c] != '1') continue;
                markVisited(grid, r, c);
                ++count;
            }
        }

        return count;
    }

private:
    void markVisited(vector<vector<char>>& grid, int r, int c) {
        const int rows = static_cast<int>(grid.size());
        const int cols = static_cast<int>(grid[0].size());

        bool outOfBounds = (r < 0 || c < 0 || r >= rows || c >= cols);
        if (outOfBounds || grid[r][c] != '1') {
            return;
        }

        grid[r][c] = '0';

        constexpr int dirs[4][2] = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (const auto& d : dirs) {
            markVisited(grid, r + d[0], c + d[1]);
        }
    }
};
