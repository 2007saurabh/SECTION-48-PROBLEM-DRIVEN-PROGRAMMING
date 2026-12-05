import java.util.*;
public class graph_type_5 {
    public static void main(String[] args) {

        // Undirected, weighted and cyclic graph
        Map<String, List<String>> graph = new HashMap<>();
        
        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.get("A").add("B(10)");
        graph.get("B").add("A(10)");
        graph.get("B").add("C(20)");
        graph.get("C").add("B(20)");
        graph.get("C").add("A(30)");
        graph.get("A").add("C(30)");

        System.out.println("Undirected Weighted Cyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
