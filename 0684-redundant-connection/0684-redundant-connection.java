class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            int[] visited = new int[n + 1];
            if (!adj.get(u).isEmpty() && !adj.get(v).isEmpty() && dfs(adj, u, v, -1, visited)) {
                return edge;
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[0];
    }

    public boolean dfs(ArrayList<ArrayList<Integer>> adj, int node, int target, int parent, int[] visited) {
        if (node == target) return true;
        visited[node] = 1;

        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue;
            if (visited[neighbor] == 0 && dfs(adj, neighbor, target, node, visited)) {
                return true;
            }
        }
        return false;
    }
}