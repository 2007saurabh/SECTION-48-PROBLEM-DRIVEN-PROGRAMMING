import java.util.*;

class graph_type_6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Undirected, weighted, acyclic graph
        // Vertices are numbered from 0 to vertices - 1.
        // Enter edges according to the required cycle property.

        System.out.print("Enter number of vertices: ");
        int vertices = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();

        ArrayList<ArrayList<String>> adj = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges; i++) {
            System.out.print("Enter source vertex: ");
            int u = sc.nextInt();

            System.out.print("Enter destination vertex: ");
            int v = sc.nextInt();

            System.out.print("Enter edge weight: ");
            int weight = sc.nextInt();

            adj.get(u).add(v + "(" + weight + ")");
            adj.get(v).add(u + "(" + weight + ")");
        }

        System.out.println("Adjacency List:");
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " -> ");
            for (String neighbour : adj.get(i)) {
                System.out.print(neighbour + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
