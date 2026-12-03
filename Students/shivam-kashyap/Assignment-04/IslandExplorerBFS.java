import java.util.*;

class Solution {
    public int countIslands(ArrayList<String> grid) {

        int r = grid.size();
        int c = grid.get(0).length();

        char[][] arr = new char[r][c];

        for (int i = 0; i < r; i++) {
            arr[i] = grid.get(i).toCharArray();
        }

        int count = 0;

        int[] row = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] col = {-1, 0, 1, -1, 1, -1, 0, 1};

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                if (arr[i][j] == 'L') {

                    count++;

                    q.add(new int[]{i, j});
                    arr[i][j] = 'W';

                    while (!q.isEmpty()) {

                        int[] temp = q.poll();

                        int x = temp[0];
                        int y = temp[1];

                        for (int k = 0; k < 8; k++) {

                            int nx = x + row[k];
                            int ny = y + col[k];

                            if (nx >= 0 && nx < r &&
                                ny >= 0 && ny < c &&
                                arr[nx][ny] == 'L') {

                                arr[nx][ny] = 'W';
                                q.add(new int[]{nx, ny});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}