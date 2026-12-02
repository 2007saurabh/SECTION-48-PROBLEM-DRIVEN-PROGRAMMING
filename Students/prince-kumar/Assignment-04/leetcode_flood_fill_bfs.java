import java.util.*;
public class leetcode_flood_fill_bfs {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int originalColor = image[sr][sc];

        if (originalColor == color) {
            return image;
        }

        int m = image.length;
        int n = image[0].length;

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, sc});

        image[sr][sc] = color;

        int[][] dir = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            for (int i = 0; i < 4; i++) {

                int nr = r + dir[i][0];
                int nc = c + dir[i][1];

                if (nr >= 0 && nc >= 0 && nr < m && nc < n
                    && image[nr][nc] == originalColor) {

                    image[nr][nc] = color;

                    q.add(new int[]{nr, nc});
                }
            }
        }

        return image;
    }
}
