import java.util.*;
class Solution {
    public int numIslands(char[][] grid) {
        int rows=grid.length,cols=grid[0].length;
        int islands=0;
        int[] dr={1,-1,0,0};
        int[] dc={0,0,1,-1};
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]!='1')continue;
                islands++;
                grid[i][j]='0';
                q.add(new int[]{i,j});
                while(!q.isEmpty()){
                    int[] cell=q.poll();
                    for(int k=0;k<4;k++){
                        int r=cell[0]+dr[k],c=cell[1]+dc[k];
                        if(r<0||c<0||r>=rows||c>=cols||grid[r][c]!='1')continue;
                        grid[r][c]='0';
                        q.add(new int[]{r,c});
                    }
                }
            }
        }
        return islands;
    }
}
