import java.util.*;
public class graph_type_2 {
    public static void main(String[] args) {

        // Directed, weighted and acyclic graph (DAG)
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        graph.get("A").add("B(5)");
        graph.get("A").add("C(10)");
        graph.get("B").add("D(15)");
        graph.get("C").add("D(20)");

        System.out.println("Directed Weighted Acyclic Graph");
        for (String vertex : graph.keySet()) {
            System.out.println(vertex + " -> " + graph.get(vertex));
        }
    }
}
