public class Graph2{
    public static void main(String[] args){
        int[][] graph={
            {0, 9, 8, 0},
            {0, 0, 0, 7},
            {2, 0, 0, 5},
            {3, 0, 1, 0}
        };
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(graph[i][j]!=0){
                    System.out.println(i+ " -> " + j + " weight: " + graph[i][j]);
                }
            }
        }
    }
}
