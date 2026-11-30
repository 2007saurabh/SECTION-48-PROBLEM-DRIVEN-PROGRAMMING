import java.util.*;
class Solution {
    ArrayList<Integer> ans=new ArrayList<>();
    boolean[] vis;
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        vis=new boolean[adj.size()];
        go(0,adj);
        return ans;
    }
    void go(int u,ArrayList<ArrayList<Integer>> adj){
        vis[u]=true;
        ans.add(u);
        for(int i=0;i<adj.get(u).size();i++){
            int v=adj.get(u).get(i);
            if(vis[v]==false)go(v,adj);
        }
    }
}
