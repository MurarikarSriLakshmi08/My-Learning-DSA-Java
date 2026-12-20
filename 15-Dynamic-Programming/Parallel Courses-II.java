
import java.util.*;

class Solution {
    public int minNumberOfSemesters(int n, int[][] relations, int k) {

        int[] prerequisites = new int[n];

        // Build prerequisite bitmasks
        for (int[] relation : relations) {
            int prev = relation[0] - 1;
            int next = relation[1] - 1;

            prerequisites[next] |= (1 << prev);
        }

        int total = 1 << n;
        int[] dp = new int[total];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {

            if (dp[mask] == Integer.MAX_VALUE) {
                continue;
            }

            int available = 0;

            // Find courses whose prerequisites are completed
            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) == 0 &&
                    (mask & prerequisites[i]) == prerequisites[i]) {

                    available |= (1 << i);
                }
            }

            // Take all available courses if count <= k
            if (Integer.bitCount(available) <= k) {

                int nextMask = mask | available;

                dp[nextMask] = Math.min(
                    dp[nextMask],
                    dp[mask] + 1
                );

            } else {

                // Try every subset containing exactly k courses
                for (int subset = available;
                     subset > 0;
                     subset = (subset - 1) & available) {

                    if (Integer.bitCount(subset) == k) {

                        int nextMask = mask | subset;

                        dp[nextMask] = Math.min(
                            dp[nextMask],
                            dp[mask] + 1
                        );
                    }
                }
            }
        }

        return dp[total - 1];
    }
}
