
import java.util.Arrays;

class Solution {
    private static final int MOD = 1_000_000_007;
    private int[][] memo;

    public int countRoutes(int[] locations, int start,
                           int finish, int fuel) {

        int n = locations.length;

        memo = new int[n][fuel + 1];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(locations, start, finish, fuel);
    }

    private int solve(int[] locations, int city,
                      int finish, int fuel) {

        if (memo[city][fuel] != -1) {
            return memo[city][fuel];
        }

        long ways = (city == finish) ? 1 : 0;

        for (int next = 0; next < locations.length; next++) {
            if (next == city) {
                continue;
            }

            int cost = Math.abs(
                locations[city] - locations[next]
            );

            if (cost <= fuel) {
                ways += solve(
                    locations, next, finish, fuel - cost
                );

                ways %= MOD;
            }
        }

        return memo[city][fuel] = (int) ways;
    }
}
