import java.util.*;
public class graph_type_4{
    public static void main(String[] args){
        System.out.println("directed unweighted acyclic graph");
        System.out.println("subjects, a -> b means study a before b");
        LinkedHashMap<String,String[]> next=new LinkedHashMap<>();
        next.put("c",new String[]{"java","data structures"});
        next.put("java",new String[]{"spring boot"});
        next.put("data structures",new String[]{"algorithms"});
        next.put("dbms",new String[]{"spring boot"});
        next.put("algorithms",new String[]{"project"});
        next.put("spring boot",new String[]{"project"});
        for(String s:next.keySet()){
            for(String t:next.get(s))System.out.println(s+" -> "+t);
        }
        System.out.println("you can never come back to an earlier subject so no cycle");
    }
}
