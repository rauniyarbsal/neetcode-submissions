class Solution {
    public boolean validTree(int n, int[][] edges) {

        if(edges.length != n - 1) return false;

        int []parent = new int[n + 1];

        for(int i=0; i < n; i++){
            parent[i] = i;

        }

        for(int []edge: edges){
            int u = edge[0];
            int v = edge[1];

            if(!union(u, v, parent)){
                return false;

            }

        }

        return true;
    }

    public boolean union(int u, int v, int []parent){
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        if(rootU == rootV){ // cycle
            return false;

        }

        parent[rootV] = rootU; // merge components

        return true;
    }

    public int find(int node, int []parent){ // find parent using path compression
        if(parent[node] != node){

            parent[node] = find(parent[node], parent);
        }

        return parent[node];
    }
}
