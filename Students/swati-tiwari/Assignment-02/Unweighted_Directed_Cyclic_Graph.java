import java.util.*;
class Main 
{
    public static void main(String[] args) 
    {
        Map<String, List<String>> graph = new HashMap<>();

        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());

        graph.get("A").add("B");
        graph.get("B").add("C");
        graph.get("C").add("A");

        System.out.println(graph);
    }
}
