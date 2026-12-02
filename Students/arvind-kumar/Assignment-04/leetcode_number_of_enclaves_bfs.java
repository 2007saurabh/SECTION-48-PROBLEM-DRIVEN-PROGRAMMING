import java.util.*;
class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length,m=grid[0].length;
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                boolean border=i==0||j==0||i==n-1||j==m-1;
                if(border&&grid[i][j]==1){
                    grid[i][j]=0;
                    q.add(i*m+j);
                }
            }
        }
        int[] move={1,0,-1,0,1};
        while(!q.isEmpty()){
            int cell=q.poll();
            int r=cell/m,c=cell%m;
            for(int k=0;k<4;k++){
                int nr=r+move[k],nc=c+move[k+1];
                if(nr>=0&&nc>=0&&nr<n&&nc<m&&grid[nr][nc]==1){
                    grid[nr][nc]=0;
                    q.add(nr*m+nc);
                }
            }
        }
        int left=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++)left+=grid[i][j];
        }
        return left;
    }
}
