class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
    //     //this soultion get's you accepted but this isn't 100% optimal because of the times array 
    //     // we can make the adjacency list first 
        
    //     int [] dist = new int [n+1];
    //     Arrays.fill(dist,Integer.MAX_VALUE);
    //     PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
    //     dist[k]=0;
    //     q.offer(new int[]{k,0});
    //     while(!q.isEmpty()){
    //         int [] arr = q.poll();
    //         int src = arr[0];
    //         int d = arr[1];
    //         if(d>dist[src])continue;
    //         for(int i = 0; i<times.length;i++){
    //             if(times[i][0]==src){
    //                 int v = times[i][1];
    //                 int w = times[i][2];
    //                 if(d+w<dist[v]){
    //                     dist[v]=d+w;
    //                     q.offer(new int[]{v,d+w});
    //                 }
    //             }
    //         }
    //     }
    //     int max = 0;
    //     for(int i = 1;i<=n;i++){
    //         if(dist[i]==Integer.MAX_VALUE)return -1;
    //         max = Math.max(max,dist[i]);
    //     }
    //     return max;
    // 
    //this soultion get's you accepted but this isn't 100% optimal because of the times array 
        // we can make the adjacency list first 
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            adj.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        int [] dist = new int [n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        dist[k]=0;
        q.offer(new int[]{k,0});
        while(!q.isEmpty()){
            int [] arr = q.poll();
            int src = arr[0];
            int d = arr[1];
            if(d>dist[src])continue;
            for(int [] edge : adj.get(src)){ 
                int v = edge[0];
                int w = edge[1];
                if(d+w<dist[v]){
                    dist[v]=d+w;
                    q.offer(new int[]{v,d+w});
                }
                
            }
        }
        int max = 0;
        for(int i = 1;i<=n;i++){
            if(dist[i]==Integer.MAX_VALUE)return -1;
            max = Math.max(max,dist[i]);
        }
        return max;
    
    }

}