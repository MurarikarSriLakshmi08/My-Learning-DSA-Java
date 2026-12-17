import java.util.*;

class Solution {
    public int kthSmallest(int[][] matrix, int k) {

        int n = matrix.length;

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        // Add the first element of each row
        for (int i = 0; i < n; i++) {
            minHeap.offer(new int[]{matrix[i][0], i, 0});
        }

        // Extract the smallest element k times
        for (int i = 0; i < k - 1; i++) {

            int[] current = minHeap.poll();

            int row = current[1];
            int col = current[2];

            // Add the next element from the same row
            if (col + 1 < n) {
                minHeap.offer(
                    new int[]{matrix[row][col + 1], row, col + 1}
                );
            }
        }

        return minHeap.peek()[0];
    }
}
