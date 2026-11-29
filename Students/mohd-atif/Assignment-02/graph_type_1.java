import java.util.*;
public class graph_type_1 {
    public static void main(String[] args) {
        int n=4;
        int[][] edges={{0,1},{1,2},{2,3}};
        List<List<String>> adj=new ArrayList<>();
        for(int j=0;j<n;j++) adj.add(new ArrayList<>());
        for(int[] e:edges) {
            int u=e[0];
            int v=e[1];
            adj.get(u).add(e.length==3?v+"("+e[2]+")":""+v);
            adj.get(v).add(e.length==3?u+"("+e[2]+")":""+u);
        }
        for(int j=0;j<n;j++){
            System.out.println(j+" -> "+adj.get(j));
        }
    }
}
