public class graph_type_3{
    public static void main(String[] args){
        //Directed unweighted cyclic graph for a citation network.
        int[][] graph ={
            {0, 1, 0},
            {0, 0, 1},
            {0, 1, 0}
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
