class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        for(int i = 0; i < n ; i++){
            list.add(new ArrayList<>());
        }
        int [] indegree = new int[n];
        for(int u = 0;u<n;u++){
            for(int v : graph[u]){
                list.get(v).add(u);
            }  
            indegree[u] = graph[u].length;
        }
        Deque <Integer> q = new ArrayDeque<>();
        for(int i = 0;i<n;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int x = q.poll();
            res.add(x);
            for(int y : list.get(x)){
                indegree[y]--;
                if(indegree[y]==0){
                    q.offer(y);
                }
            }
        }
        Collections.sort(res);
        return res;
    }
}