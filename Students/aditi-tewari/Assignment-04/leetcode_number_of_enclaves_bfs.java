import java.util.ArrayDeque;
import java.util.Queue;

public class leetcode_number_of_enclaves_bfs {
    // BFS starts from boundary lands, marks all cells reachable from the boundary,
    // and leaves only enclosed land cells unmarked.
    public int numEnclaves(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();

        for (int row = 0; row < rows; row++) {
            if (grid[row][0] == 1) {
                grid[row][0] = 0;
                queue.offer(new int[]{row, 0});
            }
            if (grid[row][columns - 1] == 1) {
                grid[row][columns - 1] = 0;
                queue.offer(new int[]{row, columns - 1});
            }
        }
        for (int column = 0; column < columns; column++) {
            if (grid[0][column] == 1) {
                grid[0][column] = 0;
                queue.offer(new int[]{0, column});
            }
            if (grid[rows - 1][column] == 1) {
                grid[rows - 1][column] = 0;
                queue.offer(new int[]{rows - 1, column});
            }
        }

        int[] rowDirections = {-1, 1, 0, 0};
        int[] columnDirections = {0, 0, -1, 1};
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int column = cell[1];

            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + rowDirections[direction];
                int nextColumn = column + columnDirections[direction];

                if (nextRow >= 0 && nextRow < rows
                        && nextColumn >= 0 && nextColumn < columns
                        && grid[nextRow][nextColumn] == 1) {
                    grid[nextRow][nextColumn] = 0;
                    queue.offer(new int[]{nextRow, nextColumn});
                }
            }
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
}
