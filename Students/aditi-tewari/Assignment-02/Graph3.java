public class Graph3{
    public static void main(String[] args){
        int[][] graph={
            {0, 9, 0},
            {0, 0, 7},
            {2, 0, 0}
        };
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(graph[i][j]==1){
                    System.out.println(i+ " -> " + j);
                }
            }
        }
    }
}
