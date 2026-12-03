void fun(int i,vector<vector<int>>& adj,vector<int>& vis,vector<int>& ans){
    vis[i]=1;
    ans.push_back(i);

    for(int j=0;j<adj[i].size();j++){
        if(vis[adj[i][j]]==0){
            fun(adj[i][j],adj,vis,ans);
        }
    }
}

class Solution {
public:
    vector<vector<int>> getComponents(int V,vector<vector<int>>& edges){
        vector<vector<int>> adj(V);

        for(int i=0;i<edges.size();i++){
            int u=edges[i][0];
            int v=edges[i][1];

            adj[u].push_back(v);
            adj[v].push_back(u);
        }

        vector<int> vis(V,0);
        vector<vector<int>> ans;

        for(int i=0;i<V;i++){
            if(vis[i]==0){
                vector<int> temp;
                fun(i,adj,vis,temp);
                ans.push_back(temp);
            }
        }

        return ans;
    }
};