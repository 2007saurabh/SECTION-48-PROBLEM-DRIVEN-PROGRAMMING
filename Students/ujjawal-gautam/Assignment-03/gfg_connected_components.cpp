class gfg_connected_components {
public:
    int countConnected(int V, vector<vector<int>>& edges) {
        vector<int> parent(V);
        iota(parent.begin(), parent.end(), 0);

        auto find_root = [&](int x) {
            while (x != parent[x]) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        };

        int components = V;
        for (const auto& e : edges) {
            int rootA = find_root(e[0]);
            int rootB = find_root(e[1]);
            if (rootA != rootB) {
                parent[rootA] = rootB;
                --components;
            }
        }
return components;
    }
};
