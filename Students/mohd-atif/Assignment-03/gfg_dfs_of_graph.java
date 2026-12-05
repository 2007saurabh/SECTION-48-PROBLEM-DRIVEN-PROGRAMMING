
class Solution{
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> g){
        ArrayList<Integer> a=new ArrayList<>();
        boolean[] v=new boolean[g.size()];
        rec(g,v,0,a);
        return a;
    }
    void rec(ArrayList<ArrayList<Integer>> g,boolean[] v,int u,ArrayList<Integer> a){
        v[u]=true;
        a.add(u);
        for(int x:g.get(u)){
            if(!v[x])rec(g,v,x,a);
        }
    }
}
