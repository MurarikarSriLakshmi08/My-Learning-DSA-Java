
import java.util.*;

class Solution {
    public int largestIsland(int[][] grid) {
        int n = grid.length;

        int[][] directions = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };

        Map<Integer, Integer> area = new HashMap<>();
        int islandId = 2;

        // Step 1: Identify each island and calculate its area
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int size = dfs(grid, i, j, islandId);
                    area.put(islandId, size);
                    islandId++;
                }
            }
        }

        int result = 0;

        // Step 2: Find the largest existing island
        for (int size : area.values()) {
            result = Math.max(result, size);
        }

        // Step 3: Try changing each 0 into 1
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    Set<Integer> neighbors = new HashSet<>();
                    int newSize = 1;

                    for (int[] dir : directions) {
                        int nr = i + dir[0];
                        int nc = j + dir[1];

                        if (nr >= 0 && nr < n &&
                            nc >= 0 && nc < n) {

                            int id = grid[nr][nc];

                            if (id > 1 && neighbors.add(id)) {
                                newSize += area.get(id);
                            }
                        }
                    }

                    result = Math.max(result, newSize);
                }
            }
        }

        // Handles an all-zero grid
        return result == 0 ? 1 : result;
    }

    private int dfs(int[][] grid, int r, int c, int id) {
        int n = grid.length;

        if (r < 0 || r >= n || c < 0 || c >= n ||
            grid[r][c] != 1) {
            return 0;
        }

        grid[r][c] = id;

        return 1
            + dfs(grid, r + 1, c, id)
            + dfs(grid, r - 1, c, id)
            + dfs(grid, r, c + 1, id)
            + dfs(grid, r, c - 1, id);
    }
}
