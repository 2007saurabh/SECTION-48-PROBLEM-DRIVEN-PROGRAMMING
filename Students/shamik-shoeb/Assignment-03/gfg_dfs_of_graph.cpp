void fun(int ele, vector<vector<int>> &adj, vector<int>& vis, vector<int> &result){
    vis[ele]=1;
    result.push_back(ele);
    for(int i=0;i<adj[ele].size();i++){
        int x=adj[ele][i];
        
        if(vis[x]==0){
            fun(x,adj,vis,result);
        }
    }
}



class Solution {
  public:
    vector<int> dfs(vector<vector<int>>& adj) {
        int n=adj.size();
        vector<int> vis(n,0);
        vector<int> result;
        
        fun(0,adj,vis,result);
        
        return result;
        
    }
};