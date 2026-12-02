public class Weighted_Undirected_AdjMat {
    public static void main(String[] args) {
        int n = 4;
        int[][] edges = {{0, 1, 5}, {1, 2, 3}, {2, 0, 4}, {2, 3, 7}};

        int[][] matrix = new int[n][n];
        for (int[] e : edges) {
            matrix[e[0]][e[1]] = e[2];
            matrix[e[1]][e[0]] = e[2];
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
