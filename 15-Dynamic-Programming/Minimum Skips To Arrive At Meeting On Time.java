
import java.util.Arrays;

class Solution {
    public int minSkips(int[] dist, int speed, int hoursBefore) {
        int n = dist.length;
        long INF = Long.MAX_VALUE / 4;

        long[] dp = new long[n + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {
            long[] next = new long[n + 1];
            Arrays.fill(next, INF);

            for (int skips = 0; skips <= i; skips++) {
                if (dp[skips] == INF) continue;

                long time = dp[skips] + dist[i];

                if (i == n - 1) {
                    next[skips] = Math.min(next[skips], time);
                } else {
                    // Take the rest.
                    long rested = ((time + speed - 1) / speed) * speed;
                    next[skips] = Math.min(next[skips], rested);

                    // Skip the rest.
                    next[skips + 1] = Math.min(
                        next[skips + 1], time
                    );
                }
            }

            dp = next;
        }

        long deadline = (long) hoursBefore * speed;

        for (int skips = 0; skips <= n; skips++) {
            if (dp[skips] <= deadline) {
                return skips;
            }
        }

        return -1;
    }
}
