
class Solution {
    public int strangePrinter(String s) {

        // Remove consecutive duplicate characters
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                sb.append(s.charAt(i));
            }
        }

        s = sb.toString();

        int n = s.length();
        int[][] dp = new int[n][n];

        // Every single character needs one turn
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Interval DP
        for (int len = 2; len <= n; len++) {

            for (int i = 0; i + len <= n; i++) {

                int j = i + len - 1;

                dp[i][j] = dp[i + 1][j] + 1;

                for (int k = i + 1; k <= j; k++) {

                    if (s.charAt(i) == s.charAt(k)) {

                        int left = (k == i + 1)
                                ? 0 : dp[i + 1][k - 1];

                        int right = dp[k][j];

                        dp[i][j] = Math.min(
                                dp[i][j],
                                left + right
                        );
                    }
                }
            }
        }

        return dp[0][n - 1];
    }
}
