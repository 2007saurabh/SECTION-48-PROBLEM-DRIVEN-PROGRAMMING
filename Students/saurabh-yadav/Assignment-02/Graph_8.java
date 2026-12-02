/*
 * Graph Type #8: Unweighted Undirected Acyclic Graph (Unweighted Tree / Forest)
 * - Undirected: Edges go both ways (u <-> v), added to both u's and v's lists.
 * - Unweighted: No edge weights; stores only connected destination vertices.
 * - Acyclic: Contains no cycles (at most V - 1 edges for a single connected tree).
 * - Example: File-system hierarchy or family tree.
 */

import java.util.ArrayList;
import java.util.Scanner;

class Graph_8 {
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
            System.out.print("Enter u and v: ");
            int u = sc.nextInt();
            int v = sc.nextInt();

            graph.get(u).add(v);
            graph.get(v).add(u);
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