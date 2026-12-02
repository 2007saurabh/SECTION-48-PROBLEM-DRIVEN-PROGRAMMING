class Solution {
public:
    int countIslands(vector<vector<char>>& grid) {
        int n=grid.size(),m=grid[0].size();
        int ans=0;

        int dx[]={-1,-1,-1,0,0,1,1,1};
        int dy[]={-1,0,1,-1,1,-1,0,1};

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]!='L') continue;

                ans++;
                queue<pair<int,int>> q;
                q.push({i,j});
                grid[i][j]='W';

                while(!q.empty()){
                    int x=q.front().first;
                    int y=q.front().second;
                    q.pop();

                    for(int k=0;k<8;k++){
                        int nx=x+dx[k];
                        int ny=y+dy[k];

                        if(nx>=0&&ny>=0&&nx<n&&ny<m&&grid[nx][ny]=='L'){
                            grid[nx][ny]='W';
                            q.push({nx,ny});
                        }
                    }
                }
            }
        }

        return ans;
    }
};