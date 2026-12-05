import java.util.*;

public class leetcode_flood_fill_bfs {

    static class Solution {

        public int[][] floodFill(int[][] image, int sr, int sc, int color) {
            int start = image[sr][sc];
            if (start == color) return image;
            int n = image.length, m = image[0].length;
            int[] dr = {1, -1, 0, 0};
            int[] dc = {0, 0, 1, -1};
            Queue<int[]> q = new LinkedList<>();
            q.add(new int[]{sr, sc});
            image[sr][sc] = color;
            while (!q.isEmpty()) {
                int[] cur = q.poll();
                for (int k = 0; k < 4; k++) {
                    int r = cur[0] + dr[k], c = cur[1] + dc[k];
                    if (r >= 0 && c >= 0 && r < n && c < m && image[r][c] == start) {
                        image[r][c] = color;
                        q.add(new int[]{r, c});
                    }
                }
            }
            return image;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] image = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                image[i][j] = sc.nextInt();
            }
        }
        int sr = sc.nextInt();
        int scol = sc.nextInt();
        int color = sc.nextInt();

        Solution obj = new Solution();
        int[][] res = obj.floodFill(image, sr, scol, color);
        for (int[] row : res) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
}
