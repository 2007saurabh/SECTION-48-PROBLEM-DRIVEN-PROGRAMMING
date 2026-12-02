class Solution {

    public int numEnclaves(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        for (int j = 0; j < cols; j++) {
            if (grid[0][j] == 1) {
                dfs(grid, 0, j);
            }

            if (grid[rows - 1][j] == 1) {
                dfs(grid, rows - 1, j);
            }
        }

        for (int i = 0; i < rows; i++) {
            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }

            if (grid[i][cols - 1] == 1) {
                dfs(grid, i, cols - 1);
            }
        }

        int total = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    total++;
                }
            }
        }

        return total;
    }

    public void dfs(int[][] grid, int x, int y) {

        int rows = grid.length;
        int cols = grid[0].length;

        if (x < 0 || y < 0 || x >= rows || y >= cols ||
            grid[x][y] == 0) {
            return;
        }

        grid[x][y] = 0;

        dfs(grid, x - 1, y);
        dfs(grid, x + 1, y);
        dfs(grid, x, y - 1);
        dfs(grid, x, y + 1);
    }
}