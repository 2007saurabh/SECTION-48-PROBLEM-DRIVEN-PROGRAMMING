import java.util.*;
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old=image[sr][sc];
        if(old==color)return image;
        int[] dr={0,0,1,-1};
        int[] dc={1,-1,0,0};
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{sr,sc});
        image[sr][sc]=color;
        while(!q.isEmpty()){
            int[] p=q.poll();
            for(int k=0;k<4;k++){
                int r=p[0]+dr[k],c=p[1]+dc[k];
                if(r<0||c<0||r>=image.length||c>=image[0].length)continue;
                if(image[r][c]!=old)continue;
                image[r][c]=color;
                q.add(new int[]{r,c});
            }
        }
        return image;
    }
}
