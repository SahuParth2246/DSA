class Solution {
    public int countPaths(int n, int[][] roads) {
        int MOD = 1_000_000_007;

        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : roads) {
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
            adj.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        long[] dist = new long[n];
        int[] ways = new int[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<long[]> q = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        q.offer(new long[]{0, 0});

        while (!q.isEmpty()) {
            long[] arr = q.poll();
            int src = (int) arr[0];
            long d = arr[1];

            if (d > dist[src]) continue;

            for (int[] edge : adj.get(src)) {
                int v = edge[0];
                int w = edge[1];

                if (d + w < dist[v]) {
                    dist[v] = d + w;
                    ways[v] = ways[src];
                    q.offer(new long[]{v, dist[v]});
                } else if (d + w == dist[v]) {
                    ways[v] = (ways[v] + ways[src]) % MOD;
                }
            }
        }

        return ways[n - 1];
    }
}