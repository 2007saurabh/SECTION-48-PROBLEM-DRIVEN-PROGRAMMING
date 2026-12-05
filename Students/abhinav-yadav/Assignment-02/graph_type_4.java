public class graph_type_4{
    public static void main(String[] args){
        //Directed unweighted acyclic graph for build dependencies.
        int[][] graph = {
            {0, 1, 1, 0},
            {0, 0, 0, 1},
            {0, 0, 0, 1},
            {0, 0, 0, 0}
        };
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(graph[i][j]==1){
                    System.out.println(i+ " -> " + j);
                }
            }
        }
    }
}
