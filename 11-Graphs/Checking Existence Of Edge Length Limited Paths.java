
import java.util.*;

class Solution {

    public boolean[] distanceLimitedPathsExist(
            int n, int[][] edgeList, int[][] queries) {

        Arrays.sort(edgeList, (a, b) -> Integer.compare(a[2], b[2]));

        int m = queries.length;
        int[][] sortedQueries = new int[m][4];

        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i][0];
            sortedQueries[i][1] = queries[i][1];
            sortedQueries[i][2] = queries[i][2];
            sortedQueries[i][3] = i;
        }

        Arrays.sort(sortedQueries,
                (a, b) -> Integer.compare(a[2], b[2]));

        DSU dsu = new DSU(n);
        boolean[] answer = new boolean[m];

        int edgeIndex = 0;

        for (int[] query : sortedQueries) {

            int p = query[0];
            int q = query[1];
            int limit = query[2];
            int originalIndex = query[3];

            while (edgeIndex < edgeList.length &&
                    edgeList[edgeIndex][2] < limit) {

                int u = edgeList[edgeIndex][0];
                int v = edgeList[edgeIndex][1];

                dsu.union(u, v);
                edgeIndex++;
            }

            answer[originalIndex] = dsu.find(p) == dsu.find(q);
        }

        return answer;
    }

    class DSU {
        int[] parent;
        int[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);

            if (rootA == rootB) {
                return;
            }

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }
}
