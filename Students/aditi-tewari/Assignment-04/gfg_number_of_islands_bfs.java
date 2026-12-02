import java.util.ArrayDeque;
import java.util.Queue;

public class gfg_number_of_islands_bfs {
    // A BFS marks one complete 8-directionally connected island.
    public int findNumOfIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;
        int islandCount = 0;
        int[] rowDirections = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] columnDirections = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] != '1') {
                    continue;
                }

                islandCount++;
                grid[row][column] = '0';
                Queue<int[]> queue = new ArrayDeque<>();
                queue.offer(new int[]{row, column});

                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    int currentRow = cell[0];
                    int currentColumn = cell[1];

                    for (int direction = 0; direction < 8; direction++) {
                        int nextRow = currentRow + rowDirections[direction];
                        int nextColumn = currentColumn + columnDirections[direction];

                        if (nextRow >= 0 && nextRow < rows
                                && nextColumn >= 0 && nextColumn < columns
                                && grid[nextRow][nextColumn] == '1') {
                            grid[nextRow][nextColumn] = '0';
                            queue.offer(new int[]{nextRow, nextColumn});
                        }
                    }
                }
            }
        }
        return islandCount;
    }
}
