public class graph_type_5{
    public static void main(String[] args){
        //Undirected weighted cyclic graph for a road network.
        int[][] graph = {
            {0, 10, 20},
            {10, 0, 15},
            {20, 15, 0}
        };
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(graph[i][j]!=0){
                    System.out.println(i+ " -> " + j + " weight: " + graph[i][j]);
                }
            }
        }
    }
}
