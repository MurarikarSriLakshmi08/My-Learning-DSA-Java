
class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        java.util.Arrays.fill(dp, -1000);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] next = new int[totalMasks];
            java.util.Arrays.fill(next, -1000);

            for (int curr = 0; curr < totalMasks; curr++) {

                // Check horizontal adjacency
                if ((curr & (curr << 1)) != 0) {
                    continue;
                }

                // Check whether selected seats are broken
                boolean valid = true;

                for (int c = 0; c < n; c++) {
                    if ((curr & (1 << c)) != 0 &&
                        seats[r][c] == '#') {
                        valid = false;
                        break;
                    }
                }

                if (!valid) {
                    continue;
                }

                int students = Integer.bitCount(curr);

                for (int prev = 0; prev < totalMasks; prev++) {

                    // Check diagonal conflicts
                    if ((curr & (prev << 1)) != 0 ||
                        (curr & (prev >> 1)) != 0) {
                        continue;
                    }

                    next[curr] = Math.max(
                        next[curr],
                        dp[prev] + students
                    );
                }
            }

            dp = next;
        }

        int answer = 0;

        for (int value : dp) {
            answer = Math.max(answer, value);
        }

        return answer;
    }
}
