
class Solution {
    public int mergeStones(int[] stones, int k) {

        int n = stones.length;

        // Check if merging into one pile is possible
        if ((n - 1) % (k - 1) != 0) {
            return -1;
        }

        // Prefix sum for quick range-sum calculation
        int[] prefix = new int[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        int[][] dp = new int[n][n];

        // Initialize DP table
        for (int len = k; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                dp[i][j] = Integer.MAX_VALUE;

                // Split the interval into smaller groups
                for (int mid = i; mid < j; mid += k - 1) {

                    dp[i][j] = Math.min(
                        dp[i][j],
                        dp[i][mid] + dp[mid + 1][j]
                    );
                }

                // If this interval can become one pile
                if ((len - 1) % (k - 1) == 0) {

                    dp[i][j] += prefix[j + 1] - prefix[i];
                }
            }
        }

        return dp[0][n - 1];
    }
}
