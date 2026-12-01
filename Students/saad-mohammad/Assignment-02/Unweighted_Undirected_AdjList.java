
import java.util.ArrayList;
import java.util.Scanner;

public class Unweighted_Undirected_AdjList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt(); // Number of vertices
        int e = sc.nextInt(); // Number of edges

        ArrayList<Integer>[] adjList = new ArrayList[v];

        // Initialize adjacency list
        for (int i = 0; i < v; i++) {
            adjList[i] = new ArrayList<>();
        }

        // Input undirected edges
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int w = sc.nextInt();

            adjList[u].add(w);
            adjList[w].add(u);
        }

        // Print adjacency list
        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");

            for (int neighbor : adjList[i]) {
                System.out.print(neighbor + " ");
            }

            System.out.println();
        }

        sc.close();
    }
}
