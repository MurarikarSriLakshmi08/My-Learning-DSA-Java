
import java.util.Arrays;

class Solution {
    public int connectTwoGroups(List<List<Integer>> cost) {
        int m = cost.size();
        int n = cost.get(0).size();

        int totalMasks = 1 << n;
        int INF = 1_000_000_000;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 0; i < m; i++) {
            int[] next = new int[totalMasks];
            Arrays.fill(next, INF);

            for (int mask = 0; mask < totalMasks; mask++) {
                if (dp[mask] == INF) continue;

                for (int j = 0; j < n; j++) {
                    int newMask = mask | (1 << j);

                    next[newMask] = Math.min(
                        next[newMask],
                        dp[mask] + cost.get(i).get(j)
                    );

                    next[mask] = Math.min(
                        next[mask],
                        dp[mask] + cost.get(i).get(j)
                    );
                }
            }

            dp = next;
        }

        // Ensure every point in group 2 is connected.
        int[] minCost = new int[n];

        for (int j = 0; j < n; j++) {
            minCost[j] = INF;
            for (int i = 0; i < m; i++) {
                minCost[j] = Math.min(
                    minCost[j],
                    cost.get(i).get(j)
                );
            }
        }

        int answer = INF;

        for (int mask = 0; mask < totalMasks; mask++) {
            int current = dp[mask];

            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    current += minCost[j];
                }
            }

            answer = Math.min(answer, current);
        }

        return answer;
    }
}
