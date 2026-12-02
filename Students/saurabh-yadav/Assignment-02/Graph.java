/*
 * Graph Type #1: Weighted Directed Cyclic Graph
 * - Directed: Edges only go one way (u -> v), stored only in u's adjacency list.
 * - Weighted: Each edge stores a weight value (w) alongside the destination vertex (v).
 * - Cyclic: Allows paths that start and end at the same vertex (e.g., 0 -> 1 -> 2 -> 0).
 */


import java.util.ArrayList;
import java.util.Scanner;

class Graph {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        System.out.println("Vertices must be from 0 to " + (V - 1));

        for (int i = 0; i < E; i++) {
            System.out.println("\nEdge " + (i + 1) + ":");

            System.out.print("Source: ");
            int u = sc.nextInt();

            System.out.print("Destination: ");
            int v = sc.nextInt();

            System.out.print("Weight: ");
            int w = sc.nextInt();

            if (u < 0 || u >= V || v < 0 || v >= V) {
                System.out.println("Invalid vertex! Enter numbers between 0 and " + (V - 1));
                i--;
                continue;
            }

            graph.get(u).add(new int[]{v, w});
        }

        System.out.println("\nAdjacency List:");
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] edge : graph.get(i)) {
                System.out.print("(" + edge[0] + "," + edge[1] + ") ");
            }
            System.out.println();
        }

        sc.close();
    }
}