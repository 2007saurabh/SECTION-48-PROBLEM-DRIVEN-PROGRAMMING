import java.util.*;

// Undirected, unweighted, acyclic graph (forest/tree)
// Vertices are numbered 0 .. vertexCount - 1.
class graph_type_8 {
    private static final boolean DIRECTED = false;

    private static List<List<Integer>> buildGraph(Scanner in, int vertexCount, int edgeCount) {
        List<List<Integer>> graph = new ArrayList<>(Collections.nCopies(vertexCount, null));
        for (int v = 0; v < vertexCount; v++) {
            graph.set(v, new ArrayList<>());
        }
        for (int e = 1; e <= edgeCount; e++) {
            System.out.print("Edge " + e + " (from to): ");
            int from = in.nextInt();
            int to = in.nextInt();
            graph.get(from).add(to);
            if (!DIRECTED) {
                graph.get(to).add(from);
            }
        }
        return graph;
    }

    private static void show(List<List<Integer>> graph) {
        System.out.println("Adjacency List:");
        int v = 0;
        for (List<Integer> neighbours : graph) {
            StringBuilder line = new StringBuilder(v++ + " -> ");
            for (int n : neighbours) {
                line.append(n).append(' ');
            }
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Vertices: ");
            int vertexCount = in.nextInt();
            System.out.print("Edges: ");
            int edgeCount = in.nextInt();
            show(buildGraph(in, vertexCount, edgeCount));
        }
    }
}
