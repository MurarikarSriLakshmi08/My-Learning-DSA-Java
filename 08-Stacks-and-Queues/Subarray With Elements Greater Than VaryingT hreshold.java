
class Solution {
    public int validSubarraySize(int[] nums, int threshold) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        int[] stack = new int[n];
        int top = -1;

        // Previous strictly smaller element
        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] >= nums[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        top = -1;

        // Next strictly smaller element
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] >= nums[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        // Check each maximum possible subarray
        for (int i = 0; i < n; i++) {
            int length = right[i] - left[i] - 1;

            if ((long) nums[i] * length > threshold) {
                return length;
            }
        }

        return -1;
    }
}
