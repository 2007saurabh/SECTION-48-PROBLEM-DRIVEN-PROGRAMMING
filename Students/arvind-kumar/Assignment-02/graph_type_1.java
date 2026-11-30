import java.util.*;
public class graph_type_1{
    public static void main(String[] args){
        System.out.println("directed weighted cyclic graph");
        System.out.println("vending machine states, weight is seconds to reach next state");
        String[] state={"idle","coin","select","dispense","refund"};
        int[][] edges={{0,1,2},{1,2,5},{2,3,4},{3,0,3},{1,4,6},{4,0,2}};
        ArrayList<ArrayList<int[]>> adj=new ArrayList<>();
        for(int i=0;i<5;i++)adj.add(new ArrayList<>());
        for(int[] e:edges)adj.get(e[0]).add(new int[]{e[1],e[2]});
        for(int i=0;i<5;i++){
            System.out.print(state[i]+" -> ");
            for(int[] x:adj.get(i))System.out.print(state[x[0]]+"("+x[1]+") ");
            System.out.println();
        }
        System.out.println("cycle: idle -> coin -> select -> dispense -> idle");
    }
}
