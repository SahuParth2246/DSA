class Solution {
    public int findTheCity(int n, int[][] edges, int k) {
        int[][] vis = new int[n][n];
        int[] dist = new int[n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[i] = 0;

            for (int step = 0; step < n - 1; step++) {
                for (int j = 0; j < edges.length; j++) {
                    int src = edges[j][0];
                    int d = edges[j][1];
                    int w = edges[j][2];

                    if (dist[src] != Integer.MAX_VALUE && dist[src] + w < dist[d]) {
                        dist[d] = dist[src] + w;
                        if (dist[d] <= k) {
                            vis[i][d] = 1;
                            vis[d][i] = 1;
                        }
                    }

                    if (dist[d] != Integer.MAX_VALUE && dist[d] + w < dist[src]) {
                        dist[src] = dist[d] + w;
                        if (dist[src] <= k) {
                            vis[i][src] = 1;
                            vis[src][i] = 1;
                        }
                    }
                }
            }
        }

        int index = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (i != j && vis[i][j] == 1) count++;
            }
            if (min >= count) {
                min = count;
                index = i;
            }
        }
        return index;
    }
}