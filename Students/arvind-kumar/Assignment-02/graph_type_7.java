import java.util.*;
public class graph_type_7{
    public static void main(String[] args){
        System.out.println("undirected unweighted cyclic graph");
        System.out.println("friends in a class");
        String[] name={"rohit","sana","vikram","meena","farhan"};
        int[][] friends={{0,1},{1,2},{2,0},{2,3},{3,4}};
        ArrayList<ArrayList<String>> adj=new ArrayList<>();
        for(int i=0;i<5;i++)adj.add(new ArrayList<>());
        for(int[] f:friends){
            adj.get(f[0]).add(name[f[1]]);
            adj.get(f[1]).add(name[f[0]]);
        }
        for(int i=0;i<5;i++)System.out.println(name[i]+" : "+adj.get(i));
        System.out.println("cycle: rohit - sana - vikram - rohit");
    }
}
