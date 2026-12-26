
import java.util.*;

class Solution {

    public int totalStrength(int[] strength) {

        int n = strength.length;
        long MOD = 1_000_000_007L;

        int[] left = new int[n];
        int[] right = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        // Previous strictly smaller element
        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                    strength[stack.peek()] >= strength[i]) {
                stack.pop();
            }

            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        // Next smaller or equal element
        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty() &&
                    strength[stack.peek()] > strength[i]) {
                stack.pop();
            }

            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        // Prefix sums
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = (prefix[i] + strength[i]) % MOD;
        }

        // Prefix of prefix sums
        long[] prefix2 = new long[n + 2];

        for (int i = 0; i <= n; i++) {
            prefix2[i + 1] =
                    (prefix2[i] + prefix[i]) % MOD;
        }

        long answer = 0;

        for (int i = 0; i < n; i++) {

            int l = left[i];
            int r = right[i];

            long leftCount = i - l;
            long rightCount = r - i;

            long sumRight =
                    (prefix2[r + 1] - prefix2[i + 1] + MOD) % MOD;

            long sumLeft =
                    (prefix2[i + 1] - prefix2[l + 1] + MOD) % MOD;

            long contribution =
                    (leftCount * sumRight
                    - rightCount * sumLeft + MOD) % MOD;

            contribution =
                    contribution * strength[i] % MOD;

            answer = (answer + contribution) % MOD;
        }

        return (int) answer;
    }
}
