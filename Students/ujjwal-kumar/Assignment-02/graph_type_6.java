import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = scnr.nextInt();

        System.out.print("Enter number of edges: ");
        int e = scnr.nextInt();

        ArrayList<ArrayList<String>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            System.out.print("Enter source vertex: ");
            int u = scnr.nextInt();

            System.out.print("Enter destination vertex: ");
            int v = scnr.nextInt();

            System.out.print("Enter edge weight: ");
            int w = scnr.nextInt();

            graph.get(u).add(v + "(" + w + ")");
            graph.get(v).add(u + "(" + w + ")");
        }

        System.out.println("\nAdjacency List:");

        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
            for (String neighbour : graph.get(i)) {
                System.out.print(neighbour + " ");
            }
            System.out.println();
        }

        scnr.close();
    }
}
