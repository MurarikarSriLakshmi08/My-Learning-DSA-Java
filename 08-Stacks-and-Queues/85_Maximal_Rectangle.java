
class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;

        int rows = matrix.length;
        int cols = matrix[0].length;

        int[] heights = new int[cols];
        int maxArea = 0;

        for (int i = 0; i < rows; i++) {

            // Update histogram heights
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }

            // Find largest rectangle in histogram
            int[] stack = new int[cols + 1];
            int top = -1;

            for (int j = 0; j <= cols; j++) {

                int currentHeight = (j == cols) ? 0 : heights[j];

                while (top >= 0 &&
                       heights[stack[top]] > currentHeight) {

                    int height = heights[stack[top--]];

                    int width = (top == -1)
                            ? j
                            : j - stack[top] - 1;

                    maxArea = Math.max(maxArea, height * width);
                }

                if (j < cols) {
                    stack[++top] = j;
                }
            }
        }

        return maxArea;
    }
}
