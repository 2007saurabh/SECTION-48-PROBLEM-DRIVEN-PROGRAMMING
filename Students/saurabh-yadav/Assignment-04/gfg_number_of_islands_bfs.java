

class Solution {
    public int countIslands(ArrayList<String> grid) {
        int n = grid.size();
        int m = grid.get(0).length();
        boolean[][] vis = new boolean[n][m];
        int cnt = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (!vis[r][c] && grid.get(r).charAt(c) == 'L') {
                    cnt++;
                    bfs(r, c, grid, vis, n, m);
                }
            }
        }

        return cnt;
    }

    private void bfs(int sr, int sc, ArrayList<String> grid, boolean[][] vis, int n, int m) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr, sc});
        vis[sr][sc] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];

            // Check all 8 directions (horizontal, vertical, and diagonal)
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = r + dr;
                    int nc = c + dc;

                    if (nr >= 0 && nr < n && nc >= 0 && nc < m
                            && !vis[nr][nc] && grid.get(nr).charAt(nc) == 'L') {
                        vis[nr][nc] = true;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
    }
}
