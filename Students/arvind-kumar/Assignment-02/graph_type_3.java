import java.util.*;
public class graph_type_3{
    public static void main(String[] args){
        System.out.println("directed unweighted cyclic graph");
        System.out.println("who follows whom on instagram");
        String[] name={"ravi","neha","kunal","pooja","amit"};
        int[][] follow={{0,1},{1,2},{2,0},{3,0},{3,4},{4,1}};
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<name.length;i++)adj.add(new ArrayList<>());
        for(int[] f:follow)adj.get(f[0]).add(f[1]);
        for(int i=0;i<name.length;i++){
            System.out.print(name[i]+" follows ");
            for(int v:adj.get(i))System.out.print(name[v]+" ");
            System.out.println();
        }
        System.out.println("cycle: ravi -> neha -> kunal -> ravi");
    }
}
