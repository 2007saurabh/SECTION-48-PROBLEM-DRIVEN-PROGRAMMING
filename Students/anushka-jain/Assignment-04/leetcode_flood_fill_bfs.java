// LeetCode 733 - Flood Fill (using BFS)
// Starting at pixel (sr, sc), recolour every pixel that is connected to it
// (up/down/left/right) and has the same original colour with the new colour.
// Approach: BFS from the start pixel; recolouring a pixel when it is queued also
// serves as the visited mark. If the new colour equals the original colour, nothing
// changes, so return early (otherwise the BFS would never tell visited from unvisited).
// Time: O(m * n), Space: O(m * n).
// Input format for the driver: "m n", m rows of n integers, then "sr sc color".
import java.util.*;

public class leetcode_flood_fill_bfs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        int[][] image = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                image[i][j] = sc.nextInt();
        int sr = sc.nextInt(), scol = sc.nextInt(), color = sc.nextInt();
        int[][] result = new Solution().floodFill(image, sr, scol, color);
        for (int[] row : result) {
            StringBuilder sb = new StringBuilder();
            for (int x : row) sb.append(x).append(' ');
            System.out.println(sb.toString().trim());
        }
    }
}

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if (original == color) return image;
        int m = image.length, n = image[0].length;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{sr, sc});
        image[sr][sc] = color;
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int k = 0; k < 4; k++) {
                int r = cur[0] + dr[k], c = cur[1] + dc[k];
                if (r >= 0 && r < m && c >= 0 && c < n && image[r][c] == original) {
                    image[r][c] = color;
                    queue.add(new int[]{r, c});
                }
            }
        }
        return image;
    }
}
