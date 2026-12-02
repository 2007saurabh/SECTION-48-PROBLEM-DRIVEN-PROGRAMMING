class Solution 
{
    int countConnected(int V, ArrayList<ArrayList<Integer>> edges) 
    {
        ArrayList<Integer>[] adj = new ArrayList[V];
        for(int i=0;i<V;i++)
        {
            adj[i]=new ArrayList<>();
        }
        
        for(int i=0;i<edges.size();i++)
        {
            int u= edges.get(i).get(0);
            int v= edges.get(i).get(1);
            adj[u].add(v);
            adj[v].add(u);
        }
        
        Stack<Integer> st = new Stack<>();
        int count =0;
        boolean vis[] = new boolean[V];

        for(int i=0;i<V;i++)
        {
            if(!vis[i])
            {
                st.push(i);
                vis[i]=true;
                
                while(!st.isEmpty())
                {
                    int cur=st.pop();
                    for(int child:adj[cur])
                    {
                        if(!vis[child])
                        st.push(child);
                        vis[child]=true;
                    }
                }
                count++;
            }
        }
        return count;
    }

}
