import java.util.*;


public class leetcode_number_of_provinces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = sc.nextInt();
        System.out.println(new Solution().findCircleNum(m));
        sc.close();
    }
}

class Solution {
    void dfsTraverse(int start, int[][] isConnected, boolean[] visited){
        visited[start] = true;

        for(int i = 0; i < isConnected.length; i++){
            if(isConnected[start][i] == 1 && !visited[i]) dfsTraverse(i, isConnected, visited);
        }
    }
    public int findCircleNum(int[][] isConnected) {
        boolean[] visited = new boolean[isConnected.length];

        int count = 0;
        for(int i = 0; i < isConnected.length; i++){
            if(!visited[i]){
                count++;
                dfsTraverse(i, isConnected, visited);
            }
        }

        return count;
    }
}
