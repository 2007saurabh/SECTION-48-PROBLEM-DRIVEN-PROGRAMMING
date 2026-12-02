public class leetcode_number_of_islands {
    // DFS marks every visited land cell so each remaining '1' starts one island.
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int islands = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[0].length; column++) {
                if (grid[row][column] == '1') {
                    visitIsland(grid, row, column);
                    islands++;
                }
            }
        }
        return islands;
    }

    private void visitIsland(char[][] grid, int row, int column) {
        if (row < 0 || column < 0
                || row >= grid.length || column >= grid[0].length
                || grid[row][column] != '1') {
            return;
        }

        grid[row][column] = '0';
        visitIsland(grid, row + 1, column);
        visitIsland(grid, row - 1, column);
        visitIsland(grid, row, column + 1);
        visitIsland(grid, row, column - 1);
    }
}
