
import java.util.*;

class Solution {
    private int batchSize;
    private Map<Long, Integer> memo;

    public int maxHappyGroups(int batchSize, int[] groups) {
        this.batchSize = batchSize;

        int[] count = new int[batchSize];

        for (int group : groups) {
            count[group % batchSize]++;
        }

        // Groups with remainder 0 are always happy.
        int answer = count[0];

        // Pair complementary remainders.
        for (int i = 1; i <= batchSize / 2; i++) {
            int j = batchSize - i;

            if (i == j) {
                answer += count[i] / 2;
                count[i] %= 2;
            } else {
                int pairs = Math.min(count[i], count[j]);
                answer += pairs;
                count[i] -= pairs;
                count[j] -= pairs;
            }
        }

        memo = new HashMap<>();

        return answer + dfs(count, 0);
    }

    private int dfs(int[] count, int remainder) {
        long key = 0;

        for (int value : count) {
            key = key * 31 + value;
        }

        key = key * batchSize + remainder;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        int best = 0;

        for (int i = 1; i < batchSize; i++) {
            if (count[i] == 0) {
                continue;
            }

            count[i]--;

            int happy = (remainder == 0) ? 1 : 0;

            best = Math.max(
                best,
                happy + dfs(count, (remainder + i) % batchSize)
            );

            count[i]++;
        }

        memo.put(key, best);
        return best;
    }
}
