class Solution {
public:
    void fun(int i,int j,vector<vector<int>>& grid) {
        int n=grid.size();
        int m=grid[0].size();

        if(i<0 || j<0 || i>=n || j>=m || grid[i][j]==0) return;

        grid[i][j]=0;

        fun(i+1,j,grid);
        fun(i-1,j,grid);
        fun(i,j+1,grid);
        fun(i,j-1,grid);
    }

    int numEnclaves(vector<vector<int>>& grid) {
        int n=grid.size();
        int m=grid[0].size();

        for(int i=0;i<n;i++) {
            if(grid[i][0]==1) fun(i,0,grid);
            if(grid[i][m-1]==1) fun(i,m-1,grid);
        }

        for(int j=0;j<m;j++) {
            if(grid[0][j]==1) fun(0,j,grid);
            if(grid[n-1][j]==1) fun(n-1,j,grid);
        }

        int ans=0;

        for(int i=0;i<n;i++) {
            for(int j=0;j<m;j++) {
                if(grid[i][j]==1) ans++;
            }
        }

        return ans;
    }
};
