class Solution
{
public:
    int numEnclaves(vector<vector<int>>& grid)
    {
        if (grid.empty() || grid[0].empty()) return 0;

        int rows = static_cast<int>(grid.size());
        int cols = static_cast<int>(grid[0].size());
        vector<vector<bool>> seen(rows, vector<bool>(cols, false));

        for (int c = 0; c < cols; ++c)
        {
            if (!seen[0][c] && grid[0][c] == 1)
            {
                markReachable(0, c, seen, grid);
            }
            if (!seen[rows - 1][c] && grid[rows - 1][c] == 1)
            {
                markReachable(rows - 1, c, seen, grid);
            }
        }

        for (int r = 0; r < rows; ++r)
        {
            if (!seen[r][0] && grid[r][0] == 1)
            {
                markReachable(r, 0, seen, grid);
            }
            if (!seen[r][cols - 1] && grid[r][cols - 1] == 1)
            {
                markReachable(r, cols - 1, seen, grid);
            }
        }

        int enclaves = 0;
        for (int r = 0; r < rows; ++r)
        {
            for (int c = 0; c < cols; ++c)
            {
                if (!seen[r][c] && grid[r][c] == 1)
                {
                    ++enclaves;
                }
            }
        }

        return enclaves;
    }

private:
    void markReachable(int curR, int curC, vector<vector<bool>>& seen, const vector<vector<int>>& grid)
    {
        seen[curR][curC] = true;
        int rows = static_cast<int>(grid.size());
        int cols = static_cast<int>(grid[0].size());
        constexpr int dirs[4][2] = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

        for (const auto& step : dirs)
        {
            int nextR = curR + step[0];
            int nextC = curC + step[1];

            if (nextR >= 0 && nextR < rows && nextC >= 0 && nextC < cols
                && !seen[nextR][nextC] && grid[nextR][nextC] == 1)
            {
                markReachable(nextR, nextC, seen, grid);
            }
        }
    }
};
