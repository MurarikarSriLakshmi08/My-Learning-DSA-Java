
class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {
        int left = 0;
        int count = 0;

        java.util.Map<Integer, Integer> freq = new java.util.HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right],
                freq.getOrDefault(nums[right], 0) + 1);

            while (freq.size() > k) {
                int value = nums[left];

                freq.put(value, freq.get(value) - 1);

                if (freq.get(value) == 0) {
                    freq.remove(value);
                }

                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}
