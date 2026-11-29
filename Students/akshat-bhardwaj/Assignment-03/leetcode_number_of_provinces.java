class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int[] visited = new int[n];
        int provinces = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                dfs(i, isConnected, visited);
                provinces++;
            }
        }
        return provinces;
    }
    public void dfs(int node, int[][] isConnected, int[] visited) {
        visited[node] = 1;
        for (int i = 0; i < isConnected.length; i++) {
            if (isConnected[node][i] == 1 && visited[i] == 0) {
                dfs(i, isConnected, visited);
            }
        }
    }
}
