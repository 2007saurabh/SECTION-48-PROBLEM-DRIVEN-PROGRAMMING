public class graph_type_2{
    public static void main(String[] args){
        //Directed weighted acyclic graph for task scheduling.
        int[][] graph={
            {0, 9, 8, 0},
            {0, 0, 0, 7},
            {0, 0, 0, 5},
            {0, 0, 0, 0}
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
