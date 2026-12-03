void fun(int i,int j,vector<vector<int>>& image,int color,int old){
    int n=image.size(),m=image[0].size();

    if(i<0||j<0||i>=n||j>=m||image[i][j]!=old) return;

    image[i][j]=color;

    fun(i+1,j,image,color,old);
    fun(i-1,j,image,color,old);
    fun(i,j+1,image,color,old);
    fun(i,j-1,image,color,old);
}

class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image,int sr,int sc,int color){
        int old=image[sr][sc];
        if(old==color) return image;
        fun(sr,sc,image,color,old);
        return image;
    }
};