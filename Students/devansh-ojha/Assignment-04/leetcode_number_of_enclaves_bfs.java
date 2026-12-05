import java.util.*;

public class leetcode_number_of_enclaves_bfs {

    static class Solution {

        public int numEnclaves(int[][] grid) {
            int n = grid.length, m = grid[0].length;
            int[] dr = {1, -1, 0, 0};
            int[] dc = {0, 0, 1, -1};
            Queue<int[]> q = new LinkedList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    if ((i == 0 || j == 0 || i == n - 1 || j == m - 1) && grid[i][j] == 1) {
                        grid[i][j] = 0;
                        q.add(new int[]{i, j});
                    }
                }
            }
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                for (int k = 0; k < 4; k++) {
                    int r = cur[0] + dr[k], c = cur[1] + dc[k];
                    if (r >= 0 && c >= 0 && r < n && c < m && grid[r][c] == 1) {
                        grid[r][c] = 0;
                        q.add(new int[]{r, c});
                    }
                }
            }
            int count = 0;
            for (int[] row : grid) {
                for (int x : row) count += x;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] grid = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        Solution obj = new Solution();
        System.out.println(obj.numEnclaves(grid));
    }
}
