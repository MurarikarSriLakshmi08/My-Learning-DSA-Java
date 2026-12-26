
class Solution {
    public long maxPower(int[] stations, int r, int k) {
        int n = stations.length;

        // Calculate initial power using prefix sums
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stations[i];
        }

        long[] power = new long[n];
        long minPower = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int left = Math.max(0, i - r);
            int right = Math.min(n - 1, i + r);

            power[i] = prefix[right + 1] - prefix[left];
            minPower = Math.min(minPower, power[i]);
        }

        // Binary search for the answer
        long low = minPower;
        long high = minPower + k + 1L;

        while (low + 1 < high) {
            long mid = low + (high - low) / 2;

            if (canAchieve(power, n, r, k, mid)) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private boolean canAchieve(
        long[] power, int n, int r, int k, long target
    ) {
        long[] diff = new long[n + 1];

        long extra = 0;
        long used = 0;

        for (int i = 0; i < n; i++) {
            extra += diff[i];

            long current = power[i] + extra;

            if (current < target) {
                long need = target - current;

                used += need;

                if (used > k) {
                    return false;
                }

                // Add stations to help the current city
                extra += need;

                // Their effect ends after this position
                int end = Math.min(n - 1, i + 2 * r);

                diff[end + 1] -= need;
            }
        }

        return true;
    }
}
