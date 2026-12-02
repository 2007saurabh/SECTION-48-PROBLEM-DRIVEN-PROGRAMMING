
import java.util.Scanner;

public class Weighted_Directed_AdjMatrix {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt(); // Number of vertices
        int e = sc.nextInt(); // Number of edges

        int[][] adjMat = new int[v][v];

        // Input directed weighted edges
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int w = sc.nextInt();
            int weight = sc.nextInt();

            adjMat[u][w] = weight;
        }

        // Print adjacency matrix
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adjMat[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
