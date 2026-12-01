import java.util.*;
public class graph_type_6{
    public static void main(String[] args){
        System.out.println("undirected weighted acyclic graph (tree)");
        System.out.println("water pipes in hostel, weight is pipe length in metre");
        String[] place={"tank","block a","block b","mess","block c","laundry"};
        int[][] pipe={{0,1,40},{0,2,55},{1,3,20},{2,4,35},{4,5,15}};
        int total=0;
        for(int[] p:pipe){
            System.out.println(place[p[0]]+" - "+place[p[1]]+" "+p[2]+" m");
            total+=p[2];
        }
        System.out.println("total pipe "+total+" m");
        System.out.println("6 places and 5 pipes, only one path between any two places so no cycle");
    }
}
