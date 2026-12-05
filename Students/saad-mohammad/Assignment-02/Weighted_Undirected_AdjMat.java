
import java.util.Scanner;

public class Weighted_Undirected_AdjMat {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();

        int[][] adjMat = new int[v][v];

        // Input edges and weights
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int w = sc.nextInt();
            int weight = sc.nextInt();

            adjMat[u][w] = weight;
            adjMat[w][u] = weight;
        }

        // Print adjacency matrix
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adjMat[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
