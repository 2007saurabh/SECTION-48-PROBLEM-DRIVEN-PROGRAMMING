// Graph type 6: undirected, weighted, acyclic (e.g. weighted tree / MST).
// Input: V E, then E lines "u v w" (0-indexed, w > 0). Output: adjacency matrix, then adjacency list.
import java.util.ArrayList;
import java.util.Scanner;

public class graph_type_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();

        int[][] adj_Mat = new int[v][v];

        @SuppressWarnings("unchecked")
        ArrayList<int[]>[] adj_List = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            adj_List[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int wt = sc.nextInt();

            adj_Mat[a][b] = wt;
            adj_Mat[b][a] = wt;

            adj_List[a].add(new int[]{b, wt});
            adj_List[b].add(new int[]{a, wt});
        }

        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adj_Mat[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");
            for (int[] j : adj_List[i]) {
                System.out.print("(" + j[0] + ", " + j[1] + ") ");
            }
            System.out.println();
        }

        sc.close();
    }
}
/*
Sample input:
4 3
0 1 5
1 2 3
1 3 8
*/
