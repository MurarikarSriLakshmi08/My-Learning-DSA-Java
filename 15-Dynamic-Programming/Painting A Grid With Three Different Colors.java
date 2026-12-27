
import java.util.*;

class Solution {
    private static final int MOD = 1_000_000_007;

    private List<int[]> patterns = new ArrayList<>();
    private List<List<Integer>> transitions = new ArrayList<>();

    public int colorTheGrid(int m, int n) {
        generatePatterns(m, new int[m], 0);

        int size = patterns.size();

        for (int i = 0; i < size; i++) {
            transitions.add(new ArrayList<>());
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (compatible(patterns.get(i), patterns.get(j), m)) {
                    transitions.get(i).add(j);
                }
            }
        }

        long[] dp = new long[size];
        Arrays.fill(dp, 1);

        for (int col = 1; col < n; col++) {
            long[] next = new long[size];

            for (int i = 0; i < size; i++) {
                for (int j : transitions.get(i)) {
                    next[j] = (next[j] + dp[i]) % MOD;
                }
            }

            dp = next;
        }

        long answer = 0;

        for (long ways : dp) {
            answer = (answer + ways) % MOD;
        }

        return (int) answer;
    }

    private void generatePatterns(int m, int[] current, int row) {
        if (row == m) {
            patterns.add(current.clone());
            return;
        }

        for (int color = 0; color < 3; color++) {
            if (row > 0 && current[row - 1] == color) {
                continue;
            }

            current[row] = color;
            generatePatterns(m, current, row + 1);
        }
    }

    private boolean compatible(int[] a, int[] b, int m) {
        for (int i = 0; i < m; i++) {
            if (a[i] == b[i]) {
                return false;
            }
        }

        return true;
    }
}
