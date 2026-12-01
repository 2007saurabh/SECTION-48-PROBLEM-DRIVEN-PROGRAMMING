// LeetCode 547 - Number of Provinces (DFS on adjacency matrix)
// One DFS covers one province, so count how many times a DFS is started.
// Time: O(n^2), Space: O(n)

#include <vector>
using namespace std;

class Solution {
public:
    int findCircleNum(vector<vector<int>>& isConnected) {
        vector<char> marked(isConnected.size(), 0);
        int groups = 0;

        for (int i = 0; i < (int)isConnected.size(); i++) {
            if (marked[i]) continue;
            markProvince(i, isConnected, marked);
            ++groups;
        }
        return groups;
    }

private:
    void markProvince(int current, const vector<vector<int>>& matrix,
                      vector<char>& marked) {
        if (marked[current]) return;
        marked[current] = 1;

        for (int other = 0; other < (int)matrix[current].size(); other++) {
            if (matrix[current][other]) {
                markProvince(other, matrix, marked);
            }
        }
    }
};
