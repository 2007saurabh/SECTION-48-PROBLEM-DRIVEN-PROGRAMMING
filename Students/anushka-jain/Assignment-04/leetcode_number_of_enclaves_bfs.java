// LeetCode 1020 - Number of Enclaves (using BFS)
// 1 = land, 0 = sea. An enclave is a land cell that cannot walk off the grid edge
// (moving up/down/left/right over land). Return the number of such land cells.
// Idea: land connected to the boundary is NOT an enclave. Start a multi-source BFS
// from every boundary land cell and mark all land it reaches. Whatever land is left
// unmarked is enclosed, so count it.
// Time: O(m * n), Space: O(m * n).
// Input format for the driver: "m n", then m rows of n integers (0/1).
import java.util.*;

public class leetcode_number_of_enclaves_bfs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                grid[i][j] = sc.nextInt();
        System.out.println(new Solution().numEnclaves(grid));
    }
}

class Solution {
    public int numEnclaves(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean onBoundary = i == 0 || j == 0 || i == m - 1 || j == n - 1;
                if (onBoundary && grid[i][j] == 1) {
                    grid[i][j] = 0;          // mark as visited / reachable from the edge
                    queue.add(new int[]{i, j});
                }
            }
        }
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int k = 0; k < 4; k++) {
                int r = cur[0] + dr[k], c = cur[1] + dc[k];
                if (r >= 0 && r < m && c >= 0 && c < n && grid[r][c] == 1) {
                    grid[r][c] = 0;
                    queue.add(new int[]{r, c});
                }
            }
        }
        int enclaves = 0;
        for (int[] row : grid)
            for (int cell : row)
                if (cell == 1) enclaves++;
        return enclaves;
    }
}
