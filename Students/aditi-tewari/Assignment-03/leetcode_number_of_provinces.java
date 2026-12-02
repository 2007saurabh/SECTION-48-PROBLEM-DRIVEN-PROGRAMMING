public class leetcode_number_of_provinces {
    // A province is one connected component in the city adjacency matrix.
    public int findCircleNum(int[][] isConnected) {
        int cityCount = isConnected.length;
        boolean[] visited = new boolean[cityCount];
        int provinces = 0;

        for (int city = 0; city < cityCount; city++) {
            if (!visited[city]) {
                visitCity(city, isConnected, visited);
                provinces++;
            }
        }
        return provinces;
    }

    private void visitCity(int city, int[][] isConnected, boolean[] visited) {
        visited[city] = true;

        for (int neighbor = 0; neighbor < isConnected.length; neighbor++) {
            if (isConnected[city][neighbor] == 1 && !visited[neighbor]) {
                visitCity(neighbor, isConnected, visited);
            }
        }
    }
}
