import java.util.*;
class Solution {
    public int countIslands(char[][] grid) {
        int n=grid.length,m=grid[0].length;
        boolean[][] seen=new boolean[n][m];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='L'&&!seen[i][j]){
                    count++;
                    Queue<int[]> q=new LinkedList<>();
                    q.add(new int[]{i,j});
                    seen[i][j]=true;
                    while(!q.isEmpty()){
                        int[] cur=q.poll();
                        for(int a=-1;a<=1;a++){
                            for(int b=-1;b<=1;b++){
                                int x=cur[0]+a,y=cur[1]+b;
                                if(x>=0&&y>=0&&x<n&&y<m&&grid[x][y]=='L'&&!seen[x][y]){
                                    seen[x][y]=true;
                                    q.add(new int[]{x,y});
                                }
                            }
                        }
                    }
                }
            }
        }
        return count;
    }
}
