class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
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
            for(int i = 0; i<times.length;i++){
                if(times[i][0]==src){
                    int v = times[i][1];
                    int w = times[i][2];
                    if(d+w<dist[v]){
                        dist[v]=d+w;
                        q.offer(new int[]{v,d+w});
                    }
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