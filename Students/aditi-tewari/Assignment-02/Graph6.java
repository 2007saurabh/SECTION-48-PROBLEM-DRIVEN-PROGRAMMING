public class Graph2{
    public static void main(String[] args){
        int[][] graph = {
            {0, 4, 7, 0},
            {4, 0, 0, 2},
            {7, 0, 0, 0},
            {0, 2, 0, 0}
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
