
import java.util.*;

class Solution {

    public int minimumDifference(int[] nums) {

        int n = nums.length / 2;

        List<Long>[] left = new ArrayList[n + 1];
        List<Long>[] right = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            left[i] = new ArrayList<>();
            right[i] = new ArrayList<>();
        }

        generate(nums, 0, n, 0, 0L, left);
        generate(nums, n, 2 * n, 0, 0L, right);

        for (int i = 0; i <= n; i++) {
            Collections.sort(right[i]);
        }

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long answer = Long.MAX_VALUE;

        for (int k = 0; k <= n; k++) {

            List<Long> a = left[k];
            List<Long> b = right[n - k];

            for (long sumA : a) {

                long target = total - 2 * sumA;

                int index = lowerBoundForDifference(b, target);

                if (index < b.size()) {
                    long sum = sumA + b.get(index);
                    answer = Math.min(answer,
                            Math.abs(total - 2 * sum));
                }

                if (index > 0) {
                    long sum = sumA + b.get(index - 1);
                    answer = Math.min(answer,
                            Math.abs(total - 2 * sum));
                }
            }
        }

        return (int) answer;
    }

    private void generate(int[] nums, int start, int end,
                          int count, long sum,
                          List<Long>[] result) {

        if (start == end) {
            result[count].add(sum);
            return;
        }

        generate(nums, start + 1, end,
                 count, sum, result);

        generate(nums, start + 1, end,
                 count + 1, sum + nums[start], result);
    }

    private int lowerBoundForDifference(List<Long> list,
                                        long target) {

        int low = 0;
        int high = list.size();

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (2 * list.get(mid) < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
