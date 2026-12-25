
import java.util.*;

class Solution {
    public int shortestPathAllKeys(String[] grid) {
        int m = grid.length;
        int n = grid[0].length();

        int startRow = 0, startCol = 0;
        int totalKeys = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = grid[i].charAt(j);

                if (ch == '@') {
                    startRow = i;
                    startCol = j;
                }

                if (ch >= 'a' && ch <= 'f') {
                    totalKeys |= (1 << (ch - 'a'));
                }
            }
        }

        int target = totalKeys;

        boolean[][][] visited = new boolean[m][n][64];

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> queue = new LinkedList<>();

        queue.offer(new int[]{startRow, startCol, 0});
        visited[startRow][startCol][0] = true;

        int steps = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            while (size-- > 0) {
                int[] current = queue.poll();

                int r = current[0];
                int c = current[1];
                int keys = current[2];

                if (keys == target) {
                    return steps;
                }

                for (int d = 0; d < 4; d++) {
                    int nr = r + dr[d];
                    int nc = c + dc[d];

                    if (nr < 0 || nr >= m ||
                        nc < 0 || nc >= n) {
                        continue;
                    }

                    char ch = grid[nr].charAt(nc);

                    if (ch == '#') {
                        continue;
                    }

                    if (ch >= 'A' && ch <= 'F' &&
                        (keys & (1 << (ch - 'A'))) == 0) {
                        continue;
                    }

                    int newKeys = keys;

                    if (ch >= 'a' && ch <= 'f') {
                        newKeys |= (1 << (ch - 'a'));
                    }

                    if (!visited[nr][nc][newKeys]) {
                        visited[nr][nc][newKeys] = true;
                        queue.offer(new int[]{
                            nr, nc, newKeys
                        });
                    }
                }
            }

            steps++;
        }

        return -1;
    }
}
