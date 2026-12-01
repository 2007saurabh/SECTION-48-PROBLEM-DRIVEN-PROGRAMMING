
// Problem: Number of Islands


import java.util.*;

class Solution {
    void fun(char[][] grid, int i, int j) {
        int m = grid.length;
        int n = grid[0].length;

        if (i < 0 || j < 0 || i >= m || j >= n ||
            grid[i][j] != '1') {
            return;
        }

        grid[i][j] = '0';

        fun(grid, i + 1, j);
        fun(grid, i - 1, j);
        fun(grid, i, j + 1);
        fun(grid, i, j - 1);
    }

    public int numIslands(char[][] grid) {
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    fun(grid, i, j);
                }
            }
        }

        return count;
    }
}


// Problem: Number of Provinces


import java.util.*;

class Solution {
    void fun(int[][] isConnected, boolean[] visited, int i) {
        visited[i] = true;

        for (int j = 0; j < isConnected.length; j++) {
            if (isConnected[i][j] == 1 && !visited[j]) {
                fun(isConnected, visited, j);
            }
        }
    }

    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                fun(isConnected, visited, i);
            }
        }

        return count;
    }
}



// Problem: DFS of Graph


import java.util.*;

class Solution {
    void fun(int node, ArrayList<ArrayList<Integer>> adj,
             boolean[] visited, ArrayList<Integer> ans) {

        visited[node] = true;
        ans.add(node);

        for (int i : adj.get(node)) {
            if (!visited[i]) {
                fun(i, adj, visited, ans);
            }
        }
    }

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();

        boolean[] visited = new boolean[V];
        ArrayList<Integer> ans = new ArrayList<>();

        fun(0, adj, visited, ans);

        return ans;
    }
}



// Problem: Number of Connected Components


import java.util.*;

class Solution {
    void fun(ArrayList<ArrayList<Integer>> adj,
             boolean[] visited, int node) {

        visited[node] = true;

        for (int i : adj.get(node)) {
            if (!visited[i]) {
                fun(adj, visited, i);
            }
        }
    }

    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (ArrayList<Integer> edge : edges) {
            int u = edge.get(0);
            int v = edge.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[V];
        int count = 0;

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                count++;
                fun(adj, visited, i);
            }
        }

        return count;
    }
}
