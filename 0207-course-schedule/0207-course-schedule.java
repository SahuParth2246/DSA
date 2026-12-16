class Solution {
    public boolean canFinish(int V, int[][] edges) {
        ArrayList<Integer> res = new ArrayList<>();
        int [] indegree = new int[V];
        ArrayList<Integer>[] adj = new ArrayList[V];
        for (int i = 0; i < V; i++) {
            adj[i] = new ArrayList<>();
        }
        for(int [] edge: edges){
            int u = edge[0];
            int v = edge[1];
            adj[u].add(v);
        }
        for(ArrayList<Integer> row:adj){
            for(int col: row){
                indegree[col]++;
            }
        }
        Deque <Integer> q = new ArrayDeque<>();
        
        for(int i = 0;i<V;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        
        while(!q.isEmpty()){
            int ans = q.poll();
            res.add(ans);
            for(int x : adj[ans]){
                indegree[x]--;
                if(indegree[x]==0){
                    q.offer(x);
                }
            }
        }
        return res.size()==V;
    }
}