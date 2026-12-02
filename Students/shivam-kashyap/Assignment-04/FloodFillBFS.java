import java.util.*;

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int rows = image.length;
        int cols = image[0].length;

        int old = image[sr][sc];

        if (old == color) {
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

                if (nx >= 0 && nx < rows &&
                    ny >= 0 && ny < cols &&
                    image[nx][ny] == old) {

                    image[nx][ny] = color;
                    q.add(new int[]{nx, ny});
                }
            }
        }

        return image;
    }
}