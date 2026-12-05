#include <bits/stdc++.h>
using namespace std;

// LeetCode: Flood Fill using BFS.
// Input: rows cols, image matrix, then startRow startCol newColor.
// Example:
// 3 3
// 1 1 1
// 1 1 0
// 1 0 1
// 1 1 2
// Output:
// 2 2 2
// 2 2 0
// 2 0 1

class Solution {
public:
    vector<vector<int>> floodFill(vector<vector<int>>& image,
                                  int sr, int sc, int color) {
        int m = image.size(), n = image[0].size();
        int oldColor = image[sr][sc];
        if (oldColor == color) return image; // Prevent repeatedly visiting same color.

        int dr[] = {-1,1,0,0}, dc[] = {0,0,-1,1};
        queue<pair<int,int>> q;
        q.push({sr,sc});
        image[sr][sc] = color; // Recolor immediately; this also marks visited.

        while (!q.empty()) {
            auto [r,c] = q.front(); q.pop();
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k], nc = c + dc[k];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n &&
                    image[nr][nc] == oldColor) {
                    image[nr][nc] = color;
                    q.push({nr,nc});
                }
            }
        }
        return image;
    }
};

int main() {
    int rows, cols; cin >> rows >> cols;
    vector<vector<int>> image(rows, vector<int>(cols));
    for (int r = 0; r < rows; r++)
        for (int c = 0; c < cols; c++) cin >> image[r][c];
    int sr, sc, newColor; cin >> sr >> sc >> newColor;

    Solution sol;
    auto answer = sol.floodFill(image, sr, sc, newColor);
    for (const auto& row : answer) {
        for (int x : row) cout << x << " ";
        cout << '\n';
    }
    return 0;
}

// Time: O(rows*cols); Space: O(rows*cols) worst-case BFS queue.