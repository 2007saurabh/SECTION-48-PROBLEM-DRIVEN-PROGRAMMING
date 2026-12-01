import java.util.*;
public class graph_type_8{
    public static void main(String[] args){
        System.out.println("undirected unweighted acyclic graph (tree)");
        System.out.println("folders of a project");
        String[] name={"project","src","test","pom.xml","controller","service","app.java"};
        int[] parent={-1,0,0,0,1,1,1};
        for(int i=1;i<name.length;i++){
            System.out.println(name[parent[i]]+" - "+name[i]);
        }
        System.out.println("7 nodes 6 links, every item has one parent so no cycle");
    }
}
