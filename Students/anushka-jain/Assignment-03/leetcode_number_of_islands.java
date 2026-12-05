// LeetCode 200 - Number of Islands
// Graph model: each '1' cell is a node; neighbouring '1' cells (up/down/left/right)
// are connected. The answer is the number of connected components of '1' cells.
// Approach: scan the grid; on finding an unvisited '1', count one island and run an
// iterative DFS that sinks (marks as '0') every cell of that island.
// Time: O(m * n), Space: O(m * n) worst case for the stack.
// Input format for the driver: first line "m n", then m lines each with n characters (0/1).
import java.util.*;

public class leetcode_number_of_islands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        char[][] grid = new char[m][];
        for (int i = 0; i < m; i++) {
            grid[i] = sc.next().toCharArray();
        }
        System.out.println(new Solution().numIslands(grid));
    }
}

class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        int islands = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    islands++;
                    Deque<int[]> stack = new ArrayDeque<>();
                    stack.push(new int[]{i, j});
                    grid[i][j] = '0';
                    while (!stack.isEmpty()) {
                        int[] cur = stack.pop();
                        for (int k = 0; k < 4; k++) {
                            int r = cur[0] + dr[k], c = cur[1] + dc[k];
                            if (r >= 0 && r < m && c >= 0 && c < n && grid[r][c] == '1') {
                                grid[r][c] = '0';
                                stack.push(new int[]{r, c});
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }
}
