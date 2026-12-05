import java.util.*;
public class graph_type_1 {
    public static void main(String[] args) {

        // Directed, weighted and cyclic graph
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.get("A").add("B(10)");
        graph.get("B").add("C(20)");
        graph.get("C").add("A(30)");

        System.out.println("Directed Weighted Cyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
