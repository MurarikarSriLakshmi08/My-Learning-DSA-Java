
import java.util.*;

class Solution {

    public int minAbsDifference(int[] nums, int goal) {

        int n = nums.length;
        int mid = n / 2;

        List<Long> leftSums = new ArrayList<>();
        List<Long> rightSums = new ArrayList<>();

        generateSums(nums, 0, mid, 0L, leftSums);
        generateSums(nums, mid, n, 0L, rightSums);

        Collections.sort(rightSums);

        long answer = Math.abs((long) goal);

        for (long left : leftSums) {

            long target = (long) goal - left;

            int index = Collections.binarySearch(rightSums, target);

            if (index >= 0) {
                return 0;
            }

            index = -index - 1;

            if (index < rightSums.size()) {
                answer = Math.min(answer,
                        Math.abs(left + rightSums.get(index) - goal));
            }

            if (index > 0) {
                answer = Math.min(answer,
                        Math.abs(left + rightSums.get(index - 1) - goal));
            }
        }

        return (int) answer;
    }

    private void generateSums(int[] nums, int start, int end,
                              long sum, List<Long> sums) {

        if (start == end) {
            sums.add(sum);
            return;
        }

        generateSums(nums, start + 1, end,
                     sum, sums);

        generateSums(nums, start + 1, end,
                     sum + nums[start], sums);
    }
}
