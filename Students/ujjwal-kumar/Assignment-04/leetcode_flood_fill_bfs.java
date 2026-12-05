import java.util.*;

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int m = image.length;
        int n = image[0].length;

        int og = image[sr][sc];

        if (og == color) {
            return image;
        }

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, sc});
        image[sr][sc] = color;

        int[] dx = {0, 0, -1, 1};
        int[] dy = {-1, 1, 0, 0};

        while (!q.isEmpty()) {
            int[] cell = q.poll();

            int x = cell[0];
            int y = cell[1];

            for (int k = 0; k < 4; k++) {
                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && nx < m &&
                    ny >= 0 && ny < n &&
                    image[nx][ny] == og) {

                    image[nx][ny] = color;
                    q.add(new int[]{nx, ny});
                }
            }
        }

        return image;
    }
}
