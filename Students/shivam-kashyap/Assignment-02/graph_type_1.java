import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vertices = sc.nextInt();
        int edges = sc.nextInt();

        int[][] matrix = new int[vertices][vertices];

        ArrayList<int[]>[] list = new ArrayList[vertices];

        for (int i = 0; i < vertices; i++) {
            list[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges; i++) {

            int from = sc.nextInt();
            int to = sc.nextInt();
            int weight = sc.nextInt();

            matrix[from][to] = weight;

            list[from].add(new int[]{to, weight});
        }

        System.out.println("Adjacency Matrix:");

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Adjacency List:");

        for (int i = 0; i < vertices; i++) {

            System.out.print(i + " -> ");

            for (int[] edge : list[i]) {
                System.out.print("(" + edge[0] + ", " + edge[1] + ") ");
            }

            System.out.println();
        }

        sc.close();
    }
}