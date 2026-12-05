class Solution
{
public:
    int countIslands(vector<vector<char>>& grid)
    {
        if (grid.empty() || grid[0].empty()) return 0;

        int rows = static_cast<int>(grid.size());
        int cols = static_cast<int>(grid[0].size());
        vector<vector<bool>> seen(rows, vector<bool>(cols, false));
        int islands = 0;

        for (int r = 0; r < rows; ++r)
        {
            for (int c = 0; c < cols; ++c)
            {
                if (!seen[r][c] && grid[r][c] == 'L')
                {
                    ++islands;
                    exploreComponent(r, c, seen, grid);
                }
            }
        }

        return islands;
    }

private:
    void exploreComponent(int startR, int startC, vector<vector<bool>>& seen, const vector<vector<char>>& grid)
    {
        seen[startR][startC] = true;
        queue<pair<int, int>> q;
        q.emplace(startR, startC);

        int rows = static_cast<int>(grid.size());
        int cols = static_cast<int>(grid[0].size());

        while (!q.empty())
        {
            auto [curR, curC] = q.front();
            q.pop();

            for (int dr = -1; dr <= 1; ++dr)
            {
                for (int dc = -1; dc <= 1; ++dc)
                {
                    int nextR = curR + dr;
                    int nextC = curC + dc;

                    if (nextR >= 0 && nextR < rows && nextC >= 0 && nextC < cols
                        && grid[nextR][nextC] == 'L' && !seen[nextR][nextC])
                    {
                        seen[nextR][nextC] = true;
                        q.emplace(nextR, nextC);
                    }
                }
            }
        }
    }
};
