import java.util.Scanner;

public class leetcode_number_of_islands {
    static char[][] board;
    static int rows, cols;

    static void sink(int r, int c) {
        if (r < 0 || c < 0 || r >= rows || c >= cols || board[r][c] != '1') {
            return;
        }
        board[r][c] = '0';
        sink(r + 1, c);
        sink(r - 1, c);
        sink(r, c + 1);
        sink(r, c - 1);
    }

    static int numIslands(char[][] grid) {
        board = grid;
        rows = grid.length;
        cols = grid[0].length;
        int islands = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == '1') {
                    islands++;
                    sink(i, j);
                }
            }
        }
        return islands;
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        char[][] grid = new char[m][];
        for (int i = 0; i < m; i++) {
            grid[i] = sc.next().toCharArray();
        }
        final int[] answer = new int[1];
        Thread t = new Thread(null, () -> answer[0] = numIslands(grid), "dfs", 1L << 26);
        t.start();
        t.join();
        System.out.println(answer[0]);
    }
}