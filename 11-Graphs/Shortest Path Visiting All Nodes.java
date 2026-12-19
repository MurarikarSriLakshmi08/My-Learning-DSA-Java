
import java.util.*;

class Solution {
    public int shortestPathLength(int[][] graph) {

        int n = graph.length;
        int target = (1 << n) - 1;

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[n][1 << n];

        for (int i = 0; i < n; i++) {
            int mask = 1 << i;
            queue.offer(new int[]{i, mask, 0});
            visited[i][mask] = true;
        }

        while (!queue.isEmpty()) {

            int[] current = queue.poll();

            int node = current[0];
            int mask = current[1];
            int distance = current[2];

            if (mask == target) {
                return distance;
            }

            for (int neighbor : graph[node]) {

                int newMask = mask | (1 << neighbor);

                if (!visited[neighbor][newMask]) {

                    visited[neighbor][newMask] = true;

                    queue.offer(new int[]{
                        neighbor,
                        newMask,
                        distance + 1
                    });
                }
            }
        }

        return 0;
    }
}
