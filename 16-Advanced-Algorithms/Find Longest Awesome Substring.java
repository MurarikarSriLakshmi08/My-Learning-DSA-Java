
class Solution {
    public int longestAwesome(String s) {
        int[] first = new int[1 << 10];

        java.util.Arrays.fill(first, -2);

        first[0] = -1;

        int mask = 0;
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';

            // Toggle the current digit's bit
            mask ^= (1 << digit);

            // Case 1: All digits occur an even number of times
            if (first[mask] != -2) {
                maxLength = Math.max(
                    maxLength,
                    i - first[mask]
                );
            }

            // Case 2: Exactly one digit occurs an odd number of times
            for (int j = 0; j < 10; j++) {
                int target = mask ^ (1 << j);

                if (first[target] != -2) {
                    maxLength = Math.max(
                        maxLength,
                        i - first[target]
                    );
                }
            }

            // Store only the earliest occurrence
            if (first[mask] == -2) {
                first[mask] = i;
            }
        }

        return maxLength;
    }
}
