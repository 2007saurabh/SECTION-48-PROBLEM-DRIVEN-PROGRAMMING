import java.util.ArrayList;
import java.util.Scanner;

public class Weighted_Directed_AdjList {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<int[]>[] adjList = new ArrayList[v];

        for (int i = 0; i < v; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {
            int src = sc.nextInt();
            int dest = sc.nextInt();
            int wt = sc.nextInt();

            adjList[src].add(new int[] { dest, wt });
        }

        for (int i = 0; i < v; i++) {
            System.out.print(i + "->");

            for (int[] j : adjList[i]) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
