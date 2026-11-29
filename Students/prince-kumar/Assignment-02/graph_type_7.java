// Graph type 7: undirected, unweighted, cyclic (e.g. social friendships).
// Input: V E, then E lines "u v" (0-indexed). Output: adjacency matrix, then adjacency list.
import java.util.ArrayList;
import java.util.Scanner;

public class graph_type_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();

        int[][] adj_Mat = new int[v][v];

        @SuppressWarnings("unchecked")
        ArrayList<Integer>[] adj_List = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            adj_List[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            adj_Mat[a][b] = 1;
            adj_Mat[b][a] = 1;

            adj_List[a].add(b);
            adj_List[b].add(a);
        }

        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adj_Mat[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < v; i++) {
            System.out.print(i + " -> ");
            for (int num : adj_List[i]) {
                System.out.print(num + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
/*
Sample input:
4 4
0 1
1 2
2 3
3 0
*/
