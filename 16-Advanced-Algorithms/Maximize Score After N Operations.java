
import java.util.Arrays;

class Solution {
    public int maxScore(int[] nums) {
        int n = nums.length;
        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, 0);

        int[][] gcd = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                gcd[i][j] = findGCD(nums[i], nums[j]);
            }
        }

        for (int mask = 0; mask < totalMasks; mask++) {
            int count = Integer.bitCount(mask);

            if (count % 2 != 0) {
                continue;
            }

            int operation = count / 2 + 1;

            if (operation > n / 2) {
                continue;
            }

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) {
                    continue;
                }

                for (int j = i + 1; j < n; j++) {
                    if ((mask & (1 << j)) != 0) {
                        continue;
                    }

                    int newMask = mask | (1 << i) | (1 << j);

                    dp[newMask] = Math.max(
                        dp[newMask],
                        dp[mask] + operation * gcd[i][j]
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }

    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
