import java.util.ArrayList;
import java.util.List;

public class Unweighted_Undirected_AdjList {
    public static void main(String[] args) {
        int n = 4;
        int[][] edges = {{0, 1}, {1, 2}, {2, 0}, {2, 3}};

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        for (int i = 0; i < n; i++) {
            System.out.println(i + " -> " + graph.get(i));
        }
    }
}
