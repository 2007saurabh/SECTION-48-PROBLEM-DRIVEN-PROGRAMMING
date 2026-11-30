import java.util.*;
class Solution {
    ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
    boolean[] vis;
    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {
        for(int i=0;i<V;i++)adj.add(new ArrayList<>());
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        vis=new boolean[V];
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<V;i++){
            if(vis[i]==false){
                ArrayList<Integer> one=new ArrayList<>();
                go(i,one);
                ans.add(one);
            }
        }
        return ans;
    }
    void go(int u,ArrayList<Integer> one){
        vis[u]=true;
        one.add(u);
        for(int v:adj.get(u)){
            if(vis[v]==false)go(v,one);
        }
    }
}
