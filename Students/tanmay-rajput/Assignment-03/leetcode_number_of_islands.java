import java.util.*;

class leetcode_number_of_islands {

    // BFS flood fill using a queue of flattened cell indices.
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int islands = 0;
        Queue<Integer> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != '1') continue;

                islands++;
                grid[r][c] = '0';
                queue.add(r * cols + c);

                while (!queue.isEmpty()) {
                    int cell = queue.poll();
                    int cr = cell / cols, cc = cell % cols;
                    for (int k = 0; k < 4; k++) {
                        int nr = cr + dr[k], nc = cc + dc[k];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            grid[nr][nc] = '0';
                            queue.add(nr * cols + nc);
                        }
                    }
                }
            }
        }
        return islands;
    }
}
