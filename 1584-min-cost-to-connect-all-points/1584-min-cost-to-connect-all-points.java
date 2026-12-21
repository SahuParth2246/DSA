class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] vis = new boolean[n];
        int[] minDist = new int[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;

        int sum = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            int best = Integer.MAX_VALUE;

            for (int v = 0; v < n; v++) {
                if (!vis[v] && minDist[v] < best) {
                    best = minDist[v];
                    u = v;
                }
            }

            vis[u] = true;
            sum += best;

            for (int v = 0; v < n; v++) {
                if (!vis[v]) {
                    int dist = Math.abs(points[u][0] - points[v][0])
                             + Math.abs(points[u][1] - points[v][1]);
                    if (dist < minDist[v]) {
                        minDist[v] = dist;
                    }
                }
            }
        }
        return sum;
    }
}