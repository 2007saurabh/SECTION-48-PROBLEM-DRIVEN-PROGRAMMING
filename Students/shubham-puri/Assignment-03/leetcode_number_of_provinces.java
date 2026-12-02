import java.util.Scanner;

public class leetcode_number_of_provinces {
    static int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for(int city = 0; city < n; city++) {
            if (!visited[city]) {
                provinces++;

                dfs(isConnected, visited, city);
            }
        }
        return provinces;
    }

    static void dfs(int[][] isConnected, boolean[] visited, int city) {
        visited[city] = true;

        for(int next = 0; next < isConnected.length; next++) {
            if(isConnected[city][next] == 1 && !visited[next]) {

                dfs(isConnected, visited, next);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] isConnected = new int[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                
                isConnected[i][j] = sc.nextInt();
            }
        }
        System.out.println(findCircleNum(isConnected));
    }
}