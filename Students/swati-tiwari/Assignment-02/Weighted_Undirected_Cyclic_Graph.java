import java.util.*;
class Main 
{
    public static void main(String[] args) 
  {
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());

        graph.get("A").add("B(5)");
        graph.get("B").add("A(5)");

        graph.get("B").add("C(3)");
        graph.get("C").add("B(3)");

        graph.get("C").add("A(4)");
        graph.get("A").add("C(4)");

        System.out.println(graph);
    }
}
