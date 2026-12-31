class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        Arrays.fill(result, -1);

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < 2 * n; i++) {
            int current = i % n;

            while (!stack.isEmpty() && nums[current] > nums[stack.peek()]) {
                result[stack.pop()] = nums[current];
            }

            if (i < n) {
                stack.push(current);
            }
        }

        return result;
    }
}
