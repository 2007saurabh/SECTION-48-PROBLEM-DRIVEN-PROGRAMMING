/*
 * Graph Type #4: Unweighted Directed Acyclic Graph (Unweighted DAG)
 * - Directed: Edges go one way (u -> v).
 * - Unweighted: Stores only destination vertices (no weights).
 * - Acyclic: Contains no cycles (e.g., build dependencies).
 */

import java.util.ArrayList;
import java.util.Scanner;

class Graph_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int V = sc.nextInt();
        int E = sc.nextInt();

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < E; i++) {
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
