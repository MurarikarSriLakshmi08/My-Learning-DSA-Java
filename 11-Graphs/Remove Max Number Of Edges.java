
class Solution {

    class DSU {
        int[] parent;
        int[] size;
        int components;

        DSU(int n) {
            parent = new int[n + 1];
            size = new int[n + 1];
            components = n;

            for (int i = 1; i <= n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return false;
            }

            if (size[rootA] < size[rootB]) {
                int temp = rootA;
                rootA = rootB;
                rootB = temp;
            }

            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            components--;

            return true;
        }
    }

    public int maxNumEdgesToRemove(int n, int[][] edges) {

        DSU alice = new DSU(n);
        DSU bob = new DSU(n);

        int usedEdges = 0;

        // Process shared edges first
        for (int[] edge : edges) {
            if (edge[0] == 3) {
                boolean a = alice.union(edge[1], edge[2]);
                boolean b = bob.union(edge[1], edge[2]);

                if (a || b) {
                    usedEdges++;
                }
            }
        }

        // Process Alice-only and Bob-only edges
        for (int[] edge : edges) {

            if (edge[0] == 1) {
                if (alice.union(edge[1], edge[2])) {
                    usedEdges++;
                }
            } 
            else if (edge[0] == 2) {
                if (bob.union(edge[1], edge[2])) {
                    usedEdges++;
                }
            }
        }

        // Both must be fully connected
        if (alice.components != 1 || bob.components != 1) {
            return -1;
        }

        return edges.length - usedEdges;
    }
}
