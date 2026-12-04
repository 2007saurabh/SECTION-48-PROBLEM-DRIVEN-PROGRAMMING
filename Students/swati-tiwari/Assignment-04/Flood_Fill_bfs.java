import java.util.*;
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) 
    {
        int oldColor = image[sr][sc];
        if (oldColor == color) return image;

        int m = image.length, n = image[0].length;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, sc});
        image[sr][sc] = color;

        while (!q.isEmpty()) 
        {
            int[] cell = q.poll();
            for (int k = 0; k < 4; k++) 
            {
                int r = cell[0] + dr[k];
                int c = cell[1] + dc[k];

                if (r >= 0 && c >= 0 && r < m && c < n
                        && image[r][c] == oldColor) 
                {
                    image[r][c] = color;
                    q.add(new int[]{r, c});
                }
            }
        }
        return image;
    }
}
