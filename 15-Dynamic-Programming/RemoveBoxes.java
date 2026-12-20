
class Solution {
    private int[][][] memo;

    public int removeBoxes(int[] boxes) {
        int n = boxes.length;
        memo = new int[n][n][n];

        return solve(boxes, 0, n - 1, 0);
    }

    private int solve(int[] boxes, int l, int r, int k) {
        if (l > r) {
            return 0;
        }

        if (memo[l][r][k] != 0) {
            return memo[l][r][k];
        }

        int originalR = r;

        while (r > l && boxes[r] == boxes[r - 1]) {
            r--;
            k++;
        }

        int result = solve(boxes, l, r - 1, 0)
                   + (k + 1) * (k + 1);

        for (int i = l; i < r; i++) {
            if (boxes[i] == boxes[r]) {
                result = Math.max(
                    result,
                    solve(boxes, l, i, k + 1)
                    + solve(boxes, i + 1, r - 1, 0)
                );
            }
        }

        memo[l][originalR][k - (originalR - r)] = result;

        return result;
    }
}
