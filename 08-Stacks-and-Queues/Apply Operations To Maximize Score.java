
import java.util.*;

class Solution {
    static final long MOD = 1_000_000_007L;

    public int maximumScore(List<Integer> nums, int k) {
        int n = nums.size();

        int maxVal = 0;
        for (int num : nums) {
            maxVal = Math.max(maxVal, num);
        }

        // Step 1: Calculate prime scores using SPF sieve
        int[] spf = new int[maxVal + 1];

        for (int i = 2; i <= maxVal; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxVal; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

        int[] primeScore = new int[n];

        for (int i = 0; i < n; i++) {
            int x = nums.get(i);

            while (x > 1) {
                int prime = spf[x];
                primeScore[i]++;

                while (x % prime == 0) {
                    x /= prime;
                }
            }
        }

        // Step 2: Find previous greater or equal
        // and next strictly greater prime score
        int[] left = new int[n];
        int[] right = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() &&
                   primeScore[stack.peek()] < primeScore[i]) {
                stack.pop();
            }

            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() &&
                   primeScore[stack.peek()] <= primeScore[i]) {
                stack.pop();
            }

            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }

        // Step 3: Sort indices by nums value descending
        Integer[] indices = new Integer[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        indices = Arrays.stream(indices)
                .sorted((a, b) ->
                    Integer.compare(nums.get(b), nums.get(a)))
                .toArray(Integer[]::new);

        long remaining = k;
        long answer = 1;

        for (int idx : indices) {
            if (remaining == 0) {
                break;
            }

            long count = (long) (idx - left[idx])
                       * (right[idx] - idx);

            long take = Math.min(count, remaining);

            answer = (answer * modPow(nums.get(idx), take)) % MOD;

            remaining -= take;
        }

        return (int) answer;
    }

    // Fast modular exponentiation
    private long modPow(long base, long exp) {
        long result = 1;

        base %= MOD;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp >>= 1;
        }

        return result;
    }
}
