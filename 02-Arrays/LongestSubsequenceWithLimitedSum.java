import java.util.Arrays;

class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);

        int[] answer = new int[queries.length];

        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }

        for (int i = 0; i < queries.length; i++) {
            int count = 0;

            for (int sum : nums) {
                if (sum <= queries[i]) {
                    count++;
                } else {
                    break;
                }
            }

            answer[i] = count;
        }

        return answer;
    }
}
