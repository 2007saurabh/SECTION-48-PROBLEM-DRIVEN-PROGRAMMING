import java.util.*;

public class EnclaveFinderBFS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        System.out.println(numEnclaves(grid));

        sc.close();
    }

    public static int numEnclaves(int[][] grid) {

        int rows = grid.length;
        int cols = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if ((i == 0 || j == 0 || i == rows - 1 || j == cols - 1)
                        && grid[i][j] == 1) {

                    q.add(new int[]{i, j});
                    grid[i][j] = 0;
                }
            }
        }

        while (!q.isEmpty()) {

            int[] point = q.poll();

            int x = point[0];
            int y = point[1];

            for (int k = 0; k < 4; k++) {

                int nx = x + dx[k];
                int ny = y + dy[k];

                if (nx >= 0 && nx < rows &&
                    ny >= 0 && ny < cols &&
                    grid[nx][ny] == 1) {

                    grid[nx][ny] = 0;
                    q.add(new int[]{nx, ny});
                }
            }
        }

        int answer = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (grid[i][j] == 1) {
                    answer++;
                }
            }
        }

        return answer;
    }
}