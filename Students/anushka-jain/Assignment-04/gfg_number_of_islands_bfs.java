// GeeksforGeeks - Find the number of islands (using BFS)
// Grid has 'L' (land) and 'W' (water). Two land cells are connected if they touch
// horizontally, vertically OR diagonally (8 directions), as in the GfG statement.
// An island is a connected group of land cells; the answer is the number of islands.
// Approach: scan the grid; on an unvisited land cell, count one island and run BFS
// with a queue, marking every reachable land cell as visited.
// Time: O(n * m), Space: O(n * m).
// Input format for the driver: first line "n m", then n lines of m characters (L/W).
// (The character '1' is also treated as land, in case the grid uses 0/1.)
import java.util.*;

public class gfg_number_of_islands_bfs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        char[][] grid = new char[n][];
        for (int i = 0; i < n; i++) grid[i] = sc.next().toCharArray();
        System.out.println(new Solution().countIslands(grid));
    }
}

class Solution {
    private boolean isLand(char c) {
        return c == 'L' || c == '1';
    }

    public int countIslands(char[][] grid) {
        int n = grid.length, m = grid[0].length;
        boolean[][] visited = new boolean[n][m];
        int islands = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (isLand(grid[i][j]) && !visited[i][j]) {
                    islands++;
                    Queue<int[]> queue = new LinkedList<>();
                    queue.add(new int[]{i, j});
                    visited[i][j] = true;
                    while (!queue.isEmpty()) {
                        int[] cur = queue.poll();
                        for (int dr = -1; dr <= 1; dr++) {
                            for (int dc = -1; dc <= 1; dc++) {
                                if (dr == 0 && dc == 0) continue;
                                int r = cur[0] + dr, c = cur[1] + dc;
                                if (r >= 0 && r < n && c >= 0 && c < m
                                        && isLand(grid[r][c]) && !visited[r][c]) {
                                    visited[r][c] = true;
                                    queue.add(new int[]{r, c});
                                }
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }
}
