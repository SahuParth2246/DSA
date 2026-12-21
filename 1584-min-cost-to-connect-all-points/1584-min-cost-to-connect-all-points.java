class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dist = Math.abs(points[i][0] - points[j][0]) 
                        + Math.abs(points[i][1] - points[j][1]);
                adj.get(i).add(new int[]{j, dist});
                adj.get(j).add(new int[]{i, dist});
            }
        }
        int [] vis = new int [n];
        int sum = 0;
        PriorityQueue <int []> pq = new PriorityQueue<>((a,b)-> Integer.compare(a[1],b[1]));
        pq.offer(new int []{0,0});
        while(!pq.isEmpty()){
            int [] arr = pq.poll();
            int u = arr[0];
            int w = arr[1];
            if(vis[u]==1)continue;
            sum+=w;
            vis[u]=1;
            for(int [] it : adj.get(u)){
                int v = it[0];
                int x = it[1];
                if(vis[v]==0){
                    pq.offer(new int[]{v,x});
                }
            }
        }
        return sum;
    }
}