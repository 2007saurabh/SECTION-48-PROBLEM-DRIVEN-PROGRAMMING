import java.util.*;
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean[] visited=new boolean[n];
        int provinces=0;
        Queue<Integer> q=new LinkedList<>();
        for(int start=0;start<n;start++){
            if(visited[start])continue;
            provinces++;
            visited[start]=true;
            q.add(start);
            while(!q.isEmpty()){
                int city=q.poll();
                for(int other=0;other<n;other++){
                    if(isConnected[city][other]==0||visited[other])continue;
                    visited[other]=true;
                    q.add(other);
                }
            }
        }
        return provinces;
    }
}
