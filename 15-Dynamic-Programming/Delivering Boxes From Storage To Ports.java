
import java.util.*;

class Solution {
    public int boxDelivering(int[][] boxes, int portsCount,
                             int maxBoxes, int maxWeight) {

        int n = boxes.length;

        long[] prefixWeight = new long[n + 1];
        int[] portChanges = new int[n + 1];
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            prefixWeight[i] = prefixWeight[i - 1]
                            + boxes[i - 1][1];

            portChanges[i] = portChanges[i - 1];

            if (i > 1 &&
                boxes[i - 1][0] != boxes[i - 2][0]) {
                portChanges[i]++;
            }
        }

        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerLast(0);

        for (int i = 1; i <= n; i++) {

            while (!deque.isEmpty()) {
                int j = deque.peekFirst();

                if (i - j > maxBoxes ||
                    prefixWeight[i] - prefixWeight[j] > maxWeight) {
                    deque.pollFirst();
                } else {
                    break;
                }
            }

            int j = deque.peekFirst();

            dp[i] = dp[j] + portChanges[i]
                    - portChanges[j + 1] + 2;

            if (i < n) {
                long currentValue =
                    dp[i] - portChanges[i + 1];

                while (!deque.isEmpty()) {
                    int last = deque.peekLast();

                    long lastValue =
                        dp[last] - portChanges[last + 1];

                    if (lastValue <= currentValue) {
                        break;
                    }

                    deque.pollLast();
                }

                deque.offerLast(i);
            }
        }

        return (int) dp[n];
    }
}
