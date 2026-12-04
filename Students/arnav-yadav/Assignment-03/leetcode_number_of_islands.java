class Solution {

    void dfs (int i, int j, char[][] grid){

        int m = grid.length;
        int n = grid[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n || grid[i][j] == '0'){
            return;
        }

        grid[i][j] = '0';

        dfs(i - 1, j, grid);
        dfs(i + 1, j, grid);
        dfs(i, j - 1, grid);
        dfs(i, j + 1, grid);
    }

    public int numIslands(char[][] grid) {

        int count = 0;
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < grid.length; i++){

            for (int j = 0; j < grid[0].length; j++){

                if (grid[i][j] == '1'){
                    dfs(i, j, grid);
                    count++;
                }
            }
        }

        return count;
    }
}