import java.util.*;

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int v = sc.nextInt();
        int e = sc.nextInt();

        int[][] edges = new int[e][2];

        for (int i = 0; i < e; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        Solution obj = new Solution();

        ArrayList<ArrayList<Integer>> result =
                obj.getComponents(v, edges);

        for (ArrayList<Integer> group : result) {

            for (int node : group) {
                System.out.print(node + " ");
            }

            System.out.println();
        }

        System.out.println("Number of components: " + result.size());

        sc.close();
    }
}

class Solution {

    void dfs(int node, ArrayList<ArrayList<Integer>> graph,
             boolean[] visited, ArrayList<Integer> component) {

        visited[node] = true;
        component.add(node);

        for (int next : graph.get(node)) {

            if (!visited[next]) {
                dfs(next, graph, visited, component);
            }
        }
    }

    public ArrayList<ArrayList<Integer>> getComponents(
            int V, int[][] edges) {

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        boolean[] visited = new boolean[V];

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            if (!visited[i]) {

                ArrayList<Integer> component = new ArrayList<>();

                dfs(i, graph, visited, component);

                result.add(component);
            }
        }

        return result;
    }
}