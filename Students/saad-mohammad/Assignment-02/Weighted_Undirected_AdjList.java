
import java.util.ArrayList;
import java.util.Scanner;

public class Weighted_Undirected_AdjList {

    static class Edge {
        int dest;
        int weight;

        Edge(int dest, int weight) {
            this.dest = dest;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt(); // Number of vertices
        int e = sc.nextInt(); // Number of edges

        ArrayList<Edge>[] adjList = new ArrayList[v];

        // Initialize adjacency list
        for (int i = 0; i < v; i++) {
            adjList[i] = new ArrayList<>();
        }

        // Input undirected weighted edges
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int w = sc.nextInt();
            int weight = sc.nextInt();

            adjList[u].add(new Edge(w, weight));
            adjList[w].add(new Edge(u, weight));
        }

        // Print adjacency list
        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");

            for (Edge edge : adjList[i]) {
                System.out.print(
                    "(" + edge.dest + ", weight=" + edge.weight + ") "
                );
            }

            System.out.println();
        }

        sc.close();
    }
}
