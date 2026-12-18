
class Solution {
    public int numSquares(int n) {

        int[] dp = new int[n + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        for (int square = 1; square * square <= n; square++) {

            int value = square * square;

            for (int j = value; j <= n; j++) {

                dp[j] = Math.min(dp[j], dp[j - value] + 1);
            }
        }

        return dp[n];
    }
}
