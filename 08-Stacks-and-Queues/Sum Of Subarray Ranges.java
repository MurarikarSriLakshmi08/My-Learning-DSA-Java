
import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        for (int i = 0; i < n; i++) {
            long max = nums[i];
            long min = nums[i];

            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);

                sumMax += max;
                sumMin += min;
            }
        }

        return sumMax - sumMin;
    }
}
