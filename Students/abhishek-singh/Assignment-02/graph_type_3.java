import java.util.*;
public class graph_type_3 {
    public static void main(String[] args) {

        // Directed, unweighted and cyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());

        graph.get("A").add("B");
        graph.get("B").add("C");
        graph.get("C").add("A");

        System.out.println("Directed Unweighted Cyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
