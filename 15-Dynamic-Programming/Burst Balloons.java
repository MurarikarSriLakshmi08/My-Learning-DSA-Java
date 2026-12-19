
class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;

        int[] arr = new int[n + 2];
        arr[0] = 1;
        arr[n + 1] = 1;

        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        int[][] dp = new int[n + 2][n + 2];

        // len is the distance between boundaries
        for (int len = 2; len < n + 2; len++) {

            for (int left = 0; left + len < n + 2; left++) {

                int right = left + len;

                for (int last = left + 1; last < right; last++) {

                    int coins = arr[left] * arr[last] * arr[right]
                              + dp[left][last]
                              + dp[last][right];

                    dp[left][right] = Math.max(
                        dp[left][right], coins
                    );
                }
            }
        }

        return dp[0][n + 1];
    }
}
