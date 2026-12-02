public class leetcode_number_of_enclaves_dfs {
    // DFS removes every land cell reachable from a grid boundary.
    // The remaining 1-cells are enclosed and can be counted.
    public int numEnclaves(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;

        for (int row = 0; row < rows; row++) {
            removeBoundaryLand(grid, row, 0);
            removeBoundaryLand(grid, row, columns - 1);
        }
        for (int column = 0; column < columns; column++) {
            removeBoundaryLand(grid, 0, column);
            removeBoundaryLand(grid, rows - 1, column);
        }

        int enclosedLand = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) {
                    enclosedLand++;
                }
            }
        }
        return enclosedLand;
    }

    private void removeBoundaryLand(int[][] grid, int row, int column) {
        if (row < 0 || row >= grid.length
                || column < 0 || column >= grid[0].length
                || grid[row][column] != 1) {
            return;
        }

        grid[row][column] = 0;
        removeBoundaryLand(grid, row - 1, column);
        removeBoundaryLand(grid, row + 1, column);
        removeBoundaryLand(grid, row, column - 1);
        removeBoundaryLand(grid, row, column + 1);
    }
}
