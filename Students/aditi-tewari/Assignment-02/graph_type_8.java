public class graph_type_8{
    public static void main(String[] args){
        //Undirected unweighted acyclic graph: a file-system hierarchy.
        int[][] graph = {
            {0, 1, 1, 0},
            {1, 0, 0, 0},
            {1, 0, 0, 1},
            {0, 0, 1, 0}
        };
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(graph[i][j]!=0){
                    System.out.println(i+ " -> " + j);
                }
            }
        }
    }
}
