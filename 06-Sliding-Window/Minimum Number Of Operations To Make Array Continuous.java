
import java.util.Arrays;

class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        Arrays.sort(nums);

        // Remove duplicates.
        int[] unique = new int[n];
        int size = 0;

        for (int num : nums) {
            if (size == 0 || unique[size - 1] != num) {
                unique[size++] = num;
            }
        }

        int answer = n;
        int right = 0;

        for (int left = 0; left < size; left++) {
            while (right < size &&
                   unique[right] <= unique[left] + n - 1) {
                right++;
            }

            int kept = right - left;
            answer = Math.min(answer, n - kept);
        }

        return answer;
    }
}
