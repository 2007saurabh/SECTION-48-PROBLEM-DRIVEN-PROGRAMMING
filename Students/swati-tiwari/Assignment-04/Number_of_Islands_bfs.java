import java.util.*;
class Solution {
    public int countIslands(char[][] grid) 
    {
        int m = grid.length, n = grid[0].length;
        boolean[][] visited = new boolean[m][n];
        int[] dr = {-1,-1,-1,0,0,1,1,1};
        int[] dc = {-1,0,1,-1,1,-1,0,1};
        int count = 0;
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < m; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                if (grid[i][j] == 'L' && !visited[i][j]) 
                {
                    count++;
                    visited[i][j] = true;
                    q.add(new int[]{i, j});

                    while (!q.isEmpty()) 
                    {
                        int[] cell = q.poll();
                        for (int k = 0; k < 8; k++) 
                        {
                            int r = cell[0] + dr[k];
                            int c = cell[1] + dc[k];
                            if (r >= 0 && c >= 0 && r < m && c < n
                                    && grid[r][c] == 'L' && !visited[r][c]) 
                            {
                                visited[r][c] = true;
                                q.add(new int[]{r, c});
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
