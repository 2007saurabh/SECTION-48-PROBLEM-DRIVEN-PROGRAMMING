/*
 * Graph Type #3: Unweighted Directed Cyclic Graph (Unweighted Digraph)
 * - Directed: Edges only go one way (u -> v), stored only in u's adjacency list.
 * - Unweighted: No edge weights; stores only destination vertices.
 * - Cyclic: Allows paths that loop back to a starting vertex (e.g., 0 -> 1 -> 2 -> 0).
 * - Example: Citation graph or web page links.
 */

import java.util.ArrayList;
import java.util.Scanner;

class Graph_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < E; i++) {
            System.out.print("Enter source and destination: ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            graph.get(u).add(v);
        }

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int dest : graph.get(i)) {
                System.out.print(dest + " ");
            }
            System.out.println();
        }
    }
}