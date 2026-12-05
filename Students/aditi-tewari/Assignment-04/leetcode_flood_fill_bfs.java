import java.util.ArrayDeque;
import java.util.Queue;

public class leetcode_flood_fill_bfs {
    // BFS replaces only the old-color component connected to the start pixel.
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image == null || image.length == 0 || image[0].length == 0) {
            return image;
        }

        int originalColor = image[sr][sc];
        if (originalColor == color) {
            return image;
        }

        int rows = image.length;
        int columns = image[0].length;
        int[] rowDirections = {-1, 1, 0, 0};
        int[] columnDirections = {0, 0, -1, 1};
        Queue<int[]> queue = new ArrayDeque<>();

        image[sr][sc] = color;
        queue.offer(new int[]{sr, sc});

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int column = cell[1];

            for (int direction = 0; direction < 4; direction++) {
                int nextRow = row + rowDirections[direction];
                int nextColumn = column + columnDirections[direction];

                if (nextRow >= 0 && nextRow < rows
                        && nextColumn >= 0 && nextColumn < columns
                        && image[nextRow][nextColumn] == originalColor) {
                    image[nextRow][nextColumn] = color;
                    queue.offer(new int[]{nextRow, nextColumn});
                }
            }
        }
        return image;
    }
}
