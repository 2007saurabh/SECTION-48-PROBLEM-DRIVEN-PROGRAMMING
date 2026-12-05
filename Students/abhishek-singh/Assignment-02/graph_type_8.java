import java.util.*;
public class graph_type_8 {
    public static void main(String[] args) {

        // Undirected, unweighted and acyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        graph.get("A").add("B");
        graph.get("B").add("A");
        graph.get("A").add("C");
        graph.get("C").add("A");
        graph.get("B").add("D");
        graph.get("D").add("B");

        System.out.println("Undirected Unweighted Acyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
