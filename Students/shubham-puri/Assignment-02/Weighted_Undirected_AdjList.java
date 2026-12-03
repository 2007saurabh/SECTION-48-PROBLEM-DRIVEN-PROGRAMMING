import java.util.ArrayList;
import java.util.List;

public class Weighted_Undirected_AdjList {
    public static void main(String[] args) {
        int n = 4;
        int[][] edges = {{0, 1, 5}, {1, 2, 3}, {2, 0, 4}, {2, 3, 7}};

        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], e[2]});
            graph.get(e[1]).add(new int[]{e[0], e[2]});
        }

        for (int i = 0; i < n; i++) {
            System.out.print(i + " ->");
            for (int[] p : graph.get(i)) {
                System.out.print(" (" + p[0] + ", w=" + p[1] + ")");
            }
            System.out.println();
        }
    }
}
