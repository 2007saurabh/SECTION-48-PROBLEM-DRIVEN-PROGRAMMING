import java.util.Scanner;

public class leetcode_number_of_enclaves_dfs {

    static class Solution {

        void dfs(int[][] grid, int r, int c) {
            if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length) return;
            if (grid[r][c] != 1) return;
            grid[r][c] = 0;
            dfs(grid, r + 1, c);
            dfs(grid, r - 1, c);
            dfs(grid, r, c + 1);
            dfs(grid, r, c - 1);
        }

        public int numEnclaves(int[][] grid) {
            int n = grid.length, m = grid[0].length;
            for (int i = 0; i < n; i++) {
                dfs(grid, i, 0);
                dfs(grid, i, m - 1);
            }
            for (int j = 0; j < m; j++) {
                dfs(grid, 0, j);
                dfs(grid, n - 1, j);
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
