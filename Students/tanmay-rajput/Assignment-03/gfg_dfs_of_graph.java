import java.util.*;

class gfg_dfs_of_graph {

    // Iterative DFS; a per-node cursor keeps the visiting order identical to the recursive version.
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        ArrayList<Integer> order = new ArrayList<>();
        boolean[] seen = new boolean[n];
        int[] cursor = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int root = 0; root < n; root++) {
            if (seen[root]) continue;
            seen[root] = true;
            order.add(root);
            stack.push(root);

            while (!stack.isEmpty()) {
                int node = stack.peek();
                List<Integer> next = adj.get(node);
                if (cursor[node] < next.size()) {
                    int neighbour = next.get(cursor[node]++);
                    if (!seen[neighbour]) {
                        seen[neighbour] = true;
                        order.add(neighbour);
                        stack.push(neighbour);
                    }
                } else {
                    stack.pop();
                }
            }
        }
        return order;
    }
}
