
class Solution{
    public int findNumberOfComponent(int V,ArrayList<ArrayList<Integer>> g){
        boolean[] v=new boolean[V];
        int c=0;
        for(int i=0;i<V;i++){
            if(!v[i]){
                c++;
                dfs(g,v,i);
            }
        }
        return c;
    }
    void dfs(ArrayList<ArrayList<Integer>> g,boolean[] v,int u){
        v[u]=true;
        for(int x:g.get(u)){
            if(!v[x])dfs(g,v,x);
        }
    }
}
