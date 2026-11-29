import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] matrix = new int[n][n];

        ArrayList<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            matrix[u][v] = w;

            graph[u].add(new int[]{v, w});
        }

        // Printing adjacency matrix
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }

        // Printing adjacency list
        for (int i = 0; i < n; i++) {

            System.out.print(i + " -> ");

            for (int[] edge : graph[i]) {
                System.out.print("(" + edge[0] + ", " + edge[1] + ") ");
            }

            System.out.println();
        }

        sc.close();
    }
}