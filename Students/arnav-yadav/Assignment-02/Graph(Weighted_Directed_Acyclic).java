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

        graph.get("A").add("B(4)");
        graph.get("A").add("C(2)");
        graph.get("B").add("D(5)");
        graph.get("C").add("D(3)");

        System.out.println(graph);
    }
}
