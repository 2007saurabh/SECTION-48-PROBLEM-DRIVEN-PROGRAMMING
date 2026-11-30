import java.util.*;

class gfg_connected_components {

    // Counts components using a disjoint-set (union-find) instead of graph traversal.
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        int[] parent = new int[V];
        int[] size = new int[V];
        for (int i = 0; i < V; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int components = V;
        for (ArrayList<Integer> e : edges) {
            int rootA = find(parent, e.get(0));
            int rootB = find(parent, e.get(1));
            if (rootA == rootB) continue;

            if (size[rootA] < size[rootB]) {
                int tmp = rootA;
                rootA = rootB;
                rootB = tmp;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            components--;
        }
        return components;
    }

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]]; // path halving
            x = parent[x];
        }
        return x;
    }
}
