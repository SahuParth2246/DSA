class Solution {
    int[] parent;
    int[] rank;

    public int removeStones(int[][] edges) {
        int n = edges.length;
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (edges[i][0] == edges[j][0] || edges[i][1] == edges[j][1]) {
                    dsu(i, j);
                }
            }
        }

        int removed = 0;
        for (int i = 0; i < n; i++) {
            if (parent[i] != i) {
                removed++;
            }
        }
        return removed;
    }

    public int find(int node) {
        if (node == parent[node]) return node;
        return parent[node] = find(parent[node]);
    }

    public boolean dsu(int u, int v) {
        int up = find(u);
        int vp = find(v);
        if (up == vp) return false;

        if (rank[up] < rank[vp]) {
            parent[up] = vp;
        } else if (rank[vp] < rank[up]) {
            parent[vp] = up;
        } else {
            parent[vp] = up;
            rank[up]++;
        }
        return true;
    }
}