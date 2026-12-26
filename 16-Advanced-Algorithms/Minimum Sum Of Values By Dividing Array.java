
import java.util.*;

class Solution {
    private static final long INF = Long.MAX_VALUE / 4;

    public int minimumValueSum(int[] nums, int[] andValues) {
        int n = nums.length;
        int m = andValues.length;

        long[] prev = new long[n + 1];
        Arrays.fill(prev, INF);
        prev[0] = 0;

        for (int j = 0; j < m; j++) {
            long[] curr = new long[n + 1];
            Arrays.fill(curr, INF);

            List<long[]> states = new ArrayList<>();

            for (int i = 1; i <= n; i++) {
                int x = nums[i - 1];

                List<long[]> next = new ArrayList<>();

                next.add(new long[]{x, prev[i - 1]});

                for (long[] state : states) {
                    int newAnd = (int) state[0] & x;
                    long cost = state[1];

                    int last = next.size() - 1;

                    if (next.get(last)[0] == newAnd) {
                        next.get(last)[1] =
                            Math.min(next.get(last)[1], cost);
                    } else {
                        next.add(new long[]{newAnd, cost});
                    }
                }

                states = next;

                int target = andValues[j];

                for (long[] state : states) {
                    if (state[0] == target && state[1] != INF) {
                        curr[i] = Math.min(
                            curr[i],
                            state[1] + x
                        );
                    }
                }
            }

            prev = curr;
        }

        return prev[n] == INF ? -1 : (int) prev[n];
    }
}
