/*
 * Graph Type #6: Weighted Undirected Acyclic Graph (Weighted Tree / Forest)
 * - Undirected: Edges go both ways (u <-> v), added to both u's and v's lists.
 * - Weighted: Each edge stores a weight value (w) alongside the destination vertex.
 * - Acyclic: Contains no cycles (at most V - 1 edges for a single connected tree).
 * - Example: Minimum Spanning Tree (MST) or phylogenetic tree.
 */

import java.util.ArrayList;
import java.util.Scanner;

class Graph_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < E; i++) {
            System.out.print("Enter u, v, and weight: ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph.get(u).add(new int[]{v, w});
            graph.get(v).add(new int[]{u, w});
        }

        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] edge : graph.get(i)) {
                System.out.print("(" + edge[0] + "," + edge[1] + ") ");
            }
            System.out.println();
        }
    }
}