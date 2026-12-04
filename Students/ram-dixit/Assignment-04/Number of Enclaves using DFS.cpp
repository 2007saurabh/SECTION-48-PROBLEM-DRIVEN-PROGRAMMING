class Solution {
public:
    void dfs(vector<vector<int>>& grid,
             vector<vector<int>>& vis, int i, int j) {

        int m = grid.size();
        int n = grid[0].size();
        vis[i][j] = 1;

        // LEFT
        if(j-1 >= 0 && grid[i][j-1] == 1 && vis[i][j-1] == 0)
            dfs(grid, vis, i, j-1);
        // RIGHT
        if(j+1 < n && grid[i][j+1] == 1 && vis[i][j+1] == 0)
            dfs(grid, vis, i, j+1);
        // UP
        if(i-1 >= 0 && grid[i-1][j] == 1 && vis[i-1][j] == 0)
            dfs(grid, vis, i-1, j);
        // DOWN
        if(i+1 < m && grid[i+1][j] == 1 && vis[i+1][j] == 0)
            dfs(grid, vis, i+1, j);
    }
    int numEnclaves(vector<vector<int>>& grid) {
        int m = grid.size();
        int n = grid[0].size();
        vector<vector<int>> vis(m, vector<int>(n, 0));

        for(int j = 0; j < n; j++) {

            if(grid[0][j] == 1 && vis[0][j] == 0)
                dfs(grid, vis, 0, j);

            if(grid[m-1][j] == 1 && vis[m-1][j] == 0)
                dfs(grid, vis, m-1, j);
        }
        for(int i = 0; i < m; i++) {

            if(grid[i][0] == 1 && vis[i][0] == 0)
                dfs(grid, vis, i, 0);

            if(grid[i][n-1] == 1 && vis[i][n-1] == 0)
                dfs(grid, vis, i, n-1);
        }

        int count = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(grid[i][j] == 1 && vis[i][j] == 0)
                    count++;
            }
        }
        return count;
    }
};
