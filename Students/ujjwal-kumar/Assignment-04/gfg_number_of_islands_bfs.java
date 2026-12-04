
class Solution {
    public int countIslands(ArrayList<String> grid) {
        int n = grid.size();
        int m = grid.get(0).length();

        boolean[][] vis = new boolean[n][m];

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid.get(i).charAt(j) == 'L' && !vis[i][j]) {
                    count++;

                    Queue<int[]> q = new LinkedList<>();
                    q.add(new int[]{i, j});
                    vis[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] curr = q.poll();

                        int r = curr[0];
                        int c = curr[1];

                        for (int k = 0; k < 8; k++) {
                            int x = r + dx[k];
                            int y = c + dy[k];

                            if (x >= 0 && x < n &&
                                y >= 0 && y < m &&
                                grid.get(x).charAt(y) == 'L' &&
                                !vis[x][y]) {

                                vis[x][y] = true;
                                q.add(new int[]{x, y});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}

