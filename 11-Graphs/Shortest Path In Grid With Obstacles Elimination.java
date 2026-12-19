
import java.util.*;

class Solution {
    public int shortestPath(int[][] grid, int k) {

        int m = grid.length;
        int n = grid[0].length;

        if (m == 1 && n == 1) {
            return 0;
        }

        if (k >= m + n - 3) {
            return m + n - 2;
        }

        int[][] directions = {
            {0, 1},
            {0, -1},
            {1, 0},
            {-1, 0}
        };

        boolean[][][] visited = new boolean[m][n][k + 1];

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{0, 0, k, 0});
        visited[0][0][k] = true;

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int row = current[0];
            int col = current[1];
            int remaining = current[2];
            int steps = current[3];

            for (int[] dir : directions) {

                int nr = row + dir[0];
                int nc = col + dir[1];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                int newRemaining = remaining - grid[nr][nc];

                if (newRemaining < 0) {
                    continue;
                }

                if (nr == m - 1 && nc == n - 1) {
                    return steps + 1;
                }

                if (!visited[nr][nc][newRemaining]) {

                    visited[nr][nc][newRemaining] = true;

                    queue.offer(new int[]{
                        nr, nc, newRemaining, steps + 1
                    });
                }
            }
        }

        return -1;
    }
}
