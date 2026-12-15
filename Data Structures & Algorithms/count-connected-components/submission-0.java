class Solution {
    public int countComponents(int n, int[][] edges) {
        int componentCount = n;

        // Initially every node is its own parent
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // process edges in input order
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (union(u, v, parent)) {
                componentCount--;
            }
        }

        return componentCount;
    }

    public boolean union(int u, int v, int[] parent) {
        int rootU = find(u, parent);
        int rootV = find(v, parent);

        if (rootU == rootV)
            return false;
        /*
            - false → Already connected, no merge happened.
- true → Successfully merged two independent components, so decrement componentCount.
        */

        parent[rootV] = rootU; // merge Component

        return true;
    }

    public int find(int node, int[] parent) {
        if (parent[node] != node) {
            parent[node] = find(parent[node], parent);
        }

        return parent[node];
    }
}
