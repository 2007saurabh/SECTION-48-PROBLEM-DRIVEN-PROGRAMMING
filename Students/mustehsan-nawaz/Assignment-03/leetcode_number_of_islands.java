class Solution {

    void dfs(int i, int j, int m, int n, boolean[][] vis, char[][] grid) {
        if (i >= m || j >= n || i < 0 || j < 0 || grid[i][j] == '0' || vis[i][j]) {
            return;
        }

        vis[i][j] = true;

        dfs(i - 1, j, m, n, vis, grid);
        dfs(i + 1, j, m, n, vis, grid);
        dfs(i, j - 1, m, n, vis, grid);
        dfs(i, j + 1, m, n, vis, grid);
    }

    public int numIslands(char[][] grid) {

        int isLand = 0;
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] vis = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    dfs(i, j, m, n, vis, grid);
                    isLand++;
                }
            }
        }

        return isLand;

    }
}