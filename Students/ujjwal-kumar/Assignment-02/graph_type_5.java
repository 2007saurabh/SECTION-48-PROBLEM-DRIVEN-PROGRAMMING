import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int n = scnr.nextInt();
        int m = scnr.nextInt();

        int[][] matrix = new int[n][n];

        ArrayList<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = scnr.nextInt();
            int v = scnr.nextInt();
            int weight = scnr.nextInt();

            matrix[u][v] = weight;
            matrix[v][u] = weight;

            graph[u].add(new int[]{v, weight});
            graph[v].add(new int[]{u, weight});
        }

        System.out.println("Adjacency Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Adjacency List:");

        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
            for (int[] edge : graph[i]) {
                System.out.print("(" + edge[0] + ", " + edge[1] + ") ");
            }
            System.out.println();
        }

        scnr.close();
    }
}
