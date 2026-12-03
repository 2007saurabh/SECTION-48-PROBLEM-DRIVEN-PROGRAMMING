class Solution {
    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        
        for(int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] e : edges) {

            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visit = new boolean[V];
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for(int i = 0; i < V; i++) {
            if (!visit[i]) {
                ArrayList<Integer> component = new ArrayList<>();
                Deque<Integer> stack = new ArrayDeque<>();

                stack.push(i);
                visit[i] = true;
                while (!stack.isEmpty()) {
                    int node = stack.pop();
                    component.add(node);

                    for(int neighbour : adj.get(node)) {
                        if(!visit[neighbour]) {

                            visit[neighbour] = true;
                            stack.push(neighbour);
                        }
                    }
                }
                result.add(component);
            }
        }
        return result;
    }
}
