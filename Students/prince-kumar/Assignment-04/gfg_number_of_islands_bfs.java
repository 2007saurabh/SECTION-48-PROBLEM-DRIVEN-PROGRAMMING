import java.util.ArrayList;

public class gfg_number_of_islands_bfs {
    public int countIslands(ArrayList<String> grid) {
        if (grid == null || grid.isEmpty()) {
            return 0;
        }

        int m = grid.size();
        int n = grid.get(0).length();
        char[][] matrix = new char[m][n];
        for (int i = 0; i < m; i++) {
            matrix[i] = grid.get(i).toCharArray();
        }

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 'L') { 
                    count++;
                    dfs(matrix, i, j);
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid, int i, int j) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] != 'L') {
            return;
        }

        grid[i][j] = 'W';

        dfs(grid, i - 1, j);
        dfs(grid, i + 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i, j + 1);

        dfs(grid, i - 1, j - 1);
        dfs(grid, i - 1, j + 1);
        dfs(grid, i + 1, j - 1);
        dfs(grid, i + 1, j + 1);
    }
}
// It is actually dfs 