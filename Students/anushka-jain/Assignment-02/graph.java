package Students.anushka-jain.Assignment-02;

public class graph-type-1 {
     public static void main(String[] args){
        //Directed weighted cyclic graph with a cycle at 0 -> 2 -> 0.
        int [][] graph = {
            {0,9,0},
            {0,0,7},
            {2,0,0}
        };
        for(int i = 0 ; i<3 ; i++){
            for(int j = 0 ; j<3 ; j++){
                if(graph[i][j]! =0){
                    System.out.println(i+ " -> " + j + " weight: " + graph[i][j]);
                }
            }
        }
    }
    
}
   