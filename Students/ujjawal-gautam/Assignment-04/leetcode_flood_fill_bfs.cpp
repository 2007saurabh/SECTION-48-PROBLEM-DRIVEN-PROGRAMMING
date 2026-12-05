


    void dfs(vector<vector<int>>& image, int i, int j, int &oldColor, int &newColor) {
        int n = image.size();
        int m = image[0].size();
        image[i][j] = newColor;
        if (j - 1 >= 0 && image[i][j - 1] == oldColor) {
            dfs(image, i, j - 1, oldColor, newColor);
        }
        if (j + 1 < m && image[i][j + 1] == oldColor) {
            dfs(image, i, j + 1, oldColor, newColor);
        }
        if (i - 1 >= 0 && image[i - 1][j] == oldColor) {
            dfs(image, i - 1, j, oldColor, newColor);
        }
        if (i + 1 < n && image[i + 1][j] == oldColor) {
            dfs(image, i + 1, j, oldColor, newColor);
        }
    }
    class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image, int sr, int sc, int color) {
        int oldColor = imaage[sr][sc];
        if (oldColor == color) {
            return image;
        }
        dfs(image, sr, sc, oldColor, color);
        return image;
    }
};
