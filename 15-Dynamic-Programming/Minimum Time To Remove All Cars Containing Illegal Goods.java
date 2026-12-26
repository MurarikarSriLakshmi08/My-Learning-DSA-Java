
class Solution {

    public int minimumTime(String s) {

        int n = s.length();

        int[] right = new int[n + 1];

        // Minimum cost to remove illegal cars
        // from the suffix starting at i.
        for (int i = n - 1; i >= 0; i--) {

            int removeMiddle = right[i + 1]
                    + (s.charAt(i) == '1' ? 2 : 0);

            int removeFromRight = n - i;

            right[i] = Math.min(removeMiddle, removeFromRight);
        }

        int left = 0;
        int answer = right[0];

        // Calculate minimum prefix cost
        // and combine it with suffix cost.
        for (int i = 0; i < n; i++) {

            left = Math.min(
                    left + (s.charAt(i) == '1' ? 2 : 0),
                    i + 1
            );

            answer = Math.min(answer, left + right[i + 1]);
        }

        return answer;
    }
}
