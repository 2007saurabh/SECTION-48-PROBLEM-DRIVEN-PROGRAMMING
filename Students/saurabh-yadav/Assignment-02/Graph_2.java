/*
 * Graph Type #2: Weighted Directed Acyclic Graph (DAG)
 * - Directed: Edges only go one way (u -> v), stored only in u's adjacency list.
 * - Weighted: Each edge stores a weight value (w) alongside the destination vertex (v).
 * - Acyclic: Contains no cycles; any edge that creates a cycle (e.g., 2 -> 0 after 0 -> 1 -> 2) is rejected.
 * - Example: Project task scheduling with time/cost weights.
 */

import java.util.ArrayList;
import java.util.Scanner;

class Graph_2 {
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
                System.out.println("Invalid vertex! Enter no. btw 0 and " + (V - 1));
                i--;
                continue;
            }
            graph.get(u).add(new int[]{v, w});
            if (hasCycle(graph, V)) {
                System.out.println("Cycle detected! Edge (" + u + " -> " + v + ") rejected to keep graph acyclic.");
                graph.get(u).remove(graph.get(u).size() - 1);
                i--;
            }
        }
        System.out.println("\nAdjacency List (Weighted DAG):");
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");
            for (int[] edge : graph.get(i)) {
                System.out.print("(" + edge[0] + "," + edge[1] + ") ");
            }
            System.out.println();
        }
        sc.close();
    }
    // DFS helper to check if the directed graph has a cycle
    static boolean hasCycle(ArrayList<ArrayList<int[]>> graph, int V) {
        int[] state = new int[V]; // 0 = unvisited, 1 = visiting, 2 = visited
        for (int i = 0; i < V; i++) {
            if (state[i] == 0 && dfsCycle(graph, i, state)) {
                return true;
            }
        }
        return false;
    }
    static boolean dfsCycle(ArrayList<ArrayList<int[]>> graph, int curr, int[] state) {
        state[curr] = 1;
        for (int[] edge : graph.get(curr)) {
            int next = edge[0];
            if (state[next] == 1) return true;
            if (state[next] == 0 && dfsCycle(graph, next, state)) return true;
        }
        state[curr] = 2;
        return false;
    }
}