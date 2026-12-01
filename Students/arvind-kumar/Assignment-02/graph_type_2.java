import java.util.*;
public class graph_type_2{
    public static void main(String[] args){
        System.out.println("directed weighted acyclic graph");
        System.out.println("tasks of a small project, weight is days taken");
        String[] task={"idea","design","database","backend","frontend","testing","deploy"};
        int[][] edges={{0,1,2},{1,2,1},{1,4,3},{2,3,4},{3,5,2},{4,5,3},{5,6,1}};
        for(int i=0;i<edges.length;i++){
            int a=edges[i][0],b=edges[i][1],w=edges[i][2];
            System.out.println(task[a]+" -> "+task[b]+" "+w+" days");
        }
        System.out.println("every edge goes to a later task so no cycle");
    }
}
