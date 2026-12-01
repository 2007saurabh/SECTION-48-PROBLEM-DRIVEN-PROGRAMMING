import java.util.*;

// Undirected, weighted, acyclic graph (forest/tree)
// Vertices are numbered 0 .. vertexCount - 1.
class graph_type_6 {
    private static final boolean DIRECTED = false;

    private static Map<Integer, List<String>> buildGraph(Scanner in, int vertexCount, int edgeCount) {
        Map<Integer, List<String>> graph = new LinkedHashMap<>();
        for (int v = 0; v < vertexCount; v++) {
            graph.put(v, new LinkedList<>());
        }
        for (int e = 1; e <= edgeCount; e++) {
            System.out.print("Edge " + e + " (from to weight): ");
            int from = in.nextInt();
            int to = in.nextInt();
            int cost = in.nextInt();
            graph.get(from).add(to + "(" + cost + ")");
            if (!DIRECTED) {
                graph.get(to).add(from + "(" + cost + ")");
            }
        }
        return graph;
    }

    private static void show(Map<Integer, List<String>> graph) {
        System.out.println("Adjacency List:");
        for (Map.Entry<Integer, List<String>> row : graph.entrySet()) {
            StringBuilder line = new StringBuilder(row.getKey() + " -> ");
            for (String item : row.getValue()) {
                line.append(item).append(' ');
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
