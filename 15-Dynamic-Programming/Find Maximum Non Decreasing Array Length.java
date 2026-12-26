
import java.util.Arrays;

class Solution {
    public int findMaximumLength(int[] nums) {
        int n = nums.length;

        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        int[] dp = new int[n + 1];
        int[] pre = new int[n + 2];

        for (int i = 1; i <= n; i++) {
            pre[i] = Math.max(pre[i], pre[i - 1]);

            dp[i] = dp[pre[i]] + 1;

            long target = 2 * prefix[i] - prefix[pre[i]];

            int j = lowerBound(prefix, target);

            pre[j] = Math.max(pre[j], i);
        }

        return dp[n];
    }

    private int lowerBound(long[] arr, long target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
