
class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;

        int[] flip = new int[n];
        int activeFlips = 0;
        int answer = 0;

        for (int i = 0; i < n; i++) {

            // Remove flips that have expired
            if (i >= k) {
                activeFlips ^= flip[i - k];
            }

            // Check the current effective bit
            if (nums[i] == activeFlips) {

                // Not enough elements remain to flip
                if (i + k > n) {
                    return -1;
                }

                // Start a new flip
                activeFlips ^= 1;
                flip[i] = 1;
                answer++;
            }
        }

        return answer;
    }
}
