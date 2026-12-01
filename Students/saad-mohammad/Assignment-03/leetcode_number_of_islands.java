
class Solution {
    void dfs(char[][] grid, boolean[][] vis, int i, int j) {
        int n = grid.length;
        int m = grid[0].length;

        vis[i][j] = true;

        // Left
        if (j-1 >= 0 && grid[i][j-1] == '1' && !vis[i][j-1]) {
            dfs(grid, vis, i, j-1);
        }

        // Right
        if (j+1 < m && grid[i][j+1] == '1' && !vis[i][j+1]) {
            dfs(grid, vis, i, j+1);
        }

        // Up
        if (i-1 >= 0 && grid[i-1][j] == '1' && !vis[i-1][j]) {
            dfs(grid, vis, i-1, j);
        }

        // Down
        if (i+1 < n && grid[i+1][j] == '1' && !vis[i+1][j]) {
            dfs(grid, vis, i+1, j);
        }
    }

    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    count++;
                    dfs(grid, vis, i, j);
                }
            }
        }

        return count;
    }
}
