import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int n = scnr.nextInt();
        int e = scnr.nextInt();

        int[][] matrix = new int[n][n];

        ArrayList<Integer>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            int u = scnr.nextInt();
            int v = scnr.nextInt();

            matrix[u][v] = 1;
            matrix[v][u] = 1;

            graph[u].add(v);
            graph[v].add(u);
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

            for (int node : graph[i]) {
                System.out.print(node + " ");
            }

            System.out.println();
        }

        scnr.close();
    }
}
