
class Solution {
    private int[] parent;
    private int[] size;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    private int getSize(int x) {
        return size[find(x)];
    }

    public int[] hitBricks(int[][] grid, int[][] hits) {
        int m = grid.length;
        int n = grid[0].length;

        int roof = m * n;
        parent = new int[roof + 1];
        size = new int[roof + 1];

        for (int i = 0; i <= roof; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[][] directions = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0}
        };

        int[][] copy = new int[m][n];

        for (int i = 0; i < m; i++) {
            copy[i] = grid[i].clone();
        }

        for (int[] hit : hits) {
            int r = hit[0];
            int c = hit[1];

            if (copy[r][c] == 1) {
                copy[r][c] = 0;
            }
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (copy[r][c] == 1) {
                    int current = r * n + c;

                    if (r == 0) {
                        union(current, roof);
                    }

                    for (int[] d : directions) {
                        int nr = r + d[0];
                        int nc = c + d[1];

                        if (nr >= 0 && nr < m &&
                            nc >= 0 && nc < n &&
                            copy[nr][nc] == 1) {

                            union(current, nr * n + nc);
                        }
                    }
                }
            }
        }

        int[] result = new int[hits.length];

        for (int i = hits.length - 1; i >= 0; i--) {
            int r = hits[i][0];
            int c = hits[i][1];

            if (grid[r][c] == 0) {
                continue;
            }

            int before = getSize(roof);

            copy[r][c] = 1;

            int current = r * n + c;

            if (r == 0) {
                union(current, roof);
            }

            for (int[] d : directions) {
                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    copy[nr][nc] == 1) {

                    union(current, nr * n + nc);
                }
            }

            int after = getSize(roof);

            result[i] = Math.max(0, after - before - 1);
        }

        return result;
    }
}
