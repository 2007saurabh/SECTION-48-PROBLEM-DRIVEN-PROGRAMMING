import java.util.*;
public class graph_type_4 {
    public static void main(String[] args) {

        // Directed, unweighted and acyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        graph.get("A").add("B");
        graph.get("A").add("C");
        graph.get("B").add("D");
        graph.get("C").add("D");

        System.out.println("Directed Unweighted Acyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
