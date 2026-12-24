import java.util.*;

class Solution {
    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        int size = n / k;
        int total = 1 << n;

        int[] cost = new int[total];
        Arrays.fill(cost, -1);

        // Precompute valid subsets
        for (int mask = 0; mask < total; mask++) {
            if (Integer.bitCount(mask) != size) {
                continue;
            }

            boolean[] seen = new boolean[n + 1];
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            boolean valid = true;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    int value = nums[i];

                    if (seen[value]) {
                        valid = false;
                        break;
                    }

                    seen[value] = true;
                    min = Math.min(min, value);
                    max = Math.max(max, value);
                }
            }

            if (valid) {
                cost[mask] = max - min;
            }
        }

        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        // Bitmask DP
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == Integer.MAX_VALUE) {
                continue;
            }

            int first = -1;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) {
                    first = i;
                    break;
                }
            }

            if (first == -1) {
                continue;
            }

            for (int sub = 0; sub < total; sub++) {
                if (cost[sub] == -1) {
                    continue;
                }

                if ((sub & (1 << first)) == 0) {
                    continue;
                }

                if ((mask & sub) != 0) {
                    continue;
                }

                int next = mask | sub;

                dp[next] = Math.min(
                    dp[next],
                    dp[mask] + cost[sub]
                );
            }
        }

        return dp[total - 1] == Integer.MAX_VALUE
                ? -1 : dp[total - 1];
    }
}
