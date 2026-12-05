import java.util.*;

public class gfg_number_of_islands_bfs {

    static class Solution {

        void bfs(char[][] grid, int sr, int sc) {
            int n = grid.length, m = grid[0].length;
            Queue<int[]> q = new LinkedList<>();
            q.add(new int[]{sr, sc});
            grid[sr][sc] = 'W';
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                for (int dr = -1; dr <= 1; dr++) {
                    for (int dc = -1; dc <= 1; dc++) {
                        int r = cur[0] + dr, c = cur[1] + dc;
                        if (r >= 0 && c >= 0 && r < n && c < m && grid[r][c] == 'L') {
                            grid[r][c] = 'W';
                            q.add(new int[]{r, c});
                        }
                    }
                }
            }
        }

        public int countIslands(char[][] grid) {
            int count = 0;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    if (grid[i][j] == 'L') {
                        count++;
                        bfs(grid, i, j);
                    }
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }

        Solution obj = new Solution();
        System.out.println(obj.countIslands(grid));
    }
}
