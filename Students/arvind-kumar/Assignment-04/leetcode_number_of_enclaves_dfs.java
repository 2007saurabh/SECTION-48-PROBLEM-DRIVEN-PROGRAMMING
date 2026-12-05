import java.util.*;
class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length,m=grid[0].length;
        for(int i=0;i<n;i++){
            sink(grid,i,0);
            sink(grid,i,m-1);
        }
        for(int j=0;j<m;j++){
            sink(grid,0,j);
            sink(grid,n-1,j);
        }
        int ans=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1)ans++;
            }
        }
        return ans;
    }
    void sink(int[][] grid,int sr,int sc){
        if(grid[sr][sc]==0)return;
        Stack<int[]> st=new Stack<>();
        st.push(new int[]{sr,sc});
        grid[sr][sc]=0;
        while(!st.isEmpty()){
            int[] top=st.pop();
            int r=top[0],c=top[1];
            if(r+1<grid.length&&grid[r+1][c]==1){
                grid[r+1][c]=0;
                st.push(new int[]{r+1,c});
            }
            if(r-1>=0&&grid[r-1][c]==1){
                grid[r-1][c]=0;
                st.push(new int[]{r-1,c});
            }
            if(c+1<grid[0].length&&grid[r][c+1]==1){
                grid[r][c+1]=0;
                st.push(new int[]{r,c+1});
            }
            if(c-1>=0&&grid[r][c-1]==1){
                grid[r][c-1]=0;
                st.push(new int[]{r,c-1});
            }
        }
    }
}
