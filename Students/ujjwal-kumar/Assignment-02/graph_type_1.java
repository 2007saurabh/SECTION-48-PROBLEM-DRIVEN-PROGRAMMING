import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int V = scnr.nextInt();
        int E = scnr.nextInt();

        int[][] matrix = new int[V][V];
        ArrayList<int[]>[] list = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            list[i] = new ArrayList<>();
        }

        for (int i = 0; i < E; i++) {
            int from = scnr.nextInt();
            int to = scnr.nextInt();
            int weight = scnr.nextInt();

            matrix[from][to] = weight;
            list[from].add(new int[]{to, weight});
        }

        System.out.println("Adjacency Matrix:");

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Adjacency List:");

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] edge : list[i]) {
                System.out.print("(" + edge[0] + ", " + edge[1] + ") ");
            }

            System.out.println();
        }

        scnr.close();
    }
}
