import java.util.*;

class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) {
            if (grid[i][0] == 1) {
                grid[i][0] = 0;
                q.add(new int[]{i, 0});
            }
            if (grid[i][n - 1] == 1) {
                grid[i][n - 1] = 0;
                q.add(new int[]{i, n - 1});
            }
        }

        for (int j = 0; j < n; j++) {
            if (grid[0][j] == 1) {
                grid[0][j] = 0;
                q.add(new int[]{0, j});
            }
            if (grid[m - 1][j] == 1) {
                grid[m - 1][j] = 0;
                q.add(new int[]{m - 1, j});
            }
        }

        while (!q.isEmpty()) {
            int[] cell = q.poll();
            for (int k = 0; k < 4; k++) {
                int r = cell[0] + dr[k];
                int c = cell[1] + dc[k];

                if (r >= 0 && c >= 0 && r < m && c < n && grid[r][c] == 1) {
                    grid[r][c] = 0;
                    q.add(new int[]{r, c});
                }
            }
        }

        int count = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) count++;
            }
        }
        return count;
    }
}
