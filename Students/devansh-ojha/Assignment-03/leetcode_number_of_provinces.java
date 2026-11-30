import java.util.Scanner;

public class leetcode_number_of_provinces {

    static class Solution {

        void dfs(int city, int[][] isConnected, boolean[] visited) {
            visited[city] = true;
            for (int j = 0; j < isConnected.length; j++) {
                if (isConnected[city][j] == 1 && !visited[j]) {
                    dfs(j, isConnected, visited);
                }
            }
        }

        public int findCircleNum(int[][] isConnected) {
            int n = isConnected.length;
            boolean[] visited = new boolean[n];
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (!visited[i]) {
                    count++;
                    dfs(i, isConnected, visited);
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] isConnected = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                isConnected[i][j] = sc.nextInt();
            }
        }

        Solution obj = new Solution();
        System.out.println(obj.findCircleNum(isConnected));
    }
}
