import java.util.*;
public class graph_type_6 {
    public static void main(String[] args) {

        // Undirected, weighted and acyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        graph.get("A").add("B(10)");
        graph.get("B").add("A(10)");
        graph.get("A").add("C(20)");
        graph.get("C").add("A(20)");
        graph.get("B").add("D(30)");
        graph.get("D").add("B(30)");

        System.out.println("Undirected Weighted Acyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
