class Solution {
    int [] parent ;
    int [] rank;
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        parent = new int[n+1];
        rank = new int[n+1];
        for(int i = 0;i<=n;i++){
            parent[i]=i;
            rank[i]=0;
        }
        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];
            if(!dsu(u,v)){
                return new int []{u,v};
            }
        }
        return new int[]{0,0};
    }
    public int find(int node){
        if(node==parent[node])return node;
        int x = find(parent[node]);
        parent[node]=x;
        return x;
    }
    public boolean dsu(int u ,int v){
        int up = find(u);
        int vp = find(v);
        if(up == vp)return false;
        else if (rank[up]<rank[vp]){
            parent[up]=vp;
        }
        else if (rank[vp]<rank[up]){
            parent[vp]=up;
        }
        else{
            parent[vp]=up;
            rank[up]++;
        }
        return true;
    }
}