public class graph_type_7{
    public static void main(String[] args){
        //Undirected unweighted cyclic graph for social friendships.
        int[][] graph = {
            {0, 1, 1},
            {1, 0, 1},
            {1, 1, 0}
        };
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(graph[i][j]!=0){
                    System.out.println(i+ " -> " + j);
                }
            }
        }
    }
}
