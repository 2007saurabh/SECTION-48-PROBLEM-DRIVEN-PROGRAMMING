import java.util.*;
class Main 
{
    public static void main(String[] args) 
    {
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        graph.get("A").add("B(5)");
        graph.get("B").add("A(5)");

        graph.get("A").add("C(3)");
        graph.get("C").add("A(3)");

        graph.get("B").add("D(2)");
        graph.get("D").add("B(2)");

        System.out.println(graph);
    }
}
