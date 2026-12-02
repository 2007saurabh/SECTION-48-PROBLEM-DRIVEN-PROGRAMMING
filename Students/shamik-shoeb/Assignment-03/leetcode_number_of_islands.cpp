void fun(int i,int j,vector<vector<char>>& grid){
    int n=grid.size();
    int m=grid[0].size();

    if(i<0||i>=n||j<0||j>=m||grid[i][j]=='0') return;

    grid[i][j]='0';

    fun(i+1,j,grid);
    fun(i-1,j,grid);
    fun(i,j+1,grid);
    fun(i,j-1,grid);
}

class Solution {
public:
    int numIslands(vector<vector<char>>& grid){
        int n=grid.size();
        int m=grid[0].size();
        int ans=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'){
                    ans++;
                    fun(i,j,grid);
                }
            }
        }

        return ans;
    }
};