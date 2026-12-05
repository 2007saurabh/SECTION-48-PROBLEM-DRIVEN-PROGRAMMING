import java.util.*;
public class graph_type_7 {
    public static void main(String[] args) {

        // Undirected, unweighted and cyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());

        graph.get("A").add("B");
        graph.get("B").add("A");
        graph.get("B").add("C");
        graph.get("C").add("B");
        graph.get("C").add("A");
        graph.get("A").add("C");

        System.out.println("Undirected Unweighted Cyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
