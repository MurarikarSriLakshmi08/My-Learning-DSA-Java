
class Solution {
    public int findMaxValueOfEquation(int[][] points, int k) {
        java.util.Deque<int[]> deque =
            new java.util.ArrayDeque<>();

        long answer = Long.MIN_VALUE;

        for (int[] point : points) {
            int x = point[0];
            int y = point[1];

            // Remove points outside the allowed distance
            while (!deque.isEmpty() &&
                   x - deque.peekFirst()[0] > k) {
                deque.pollFirst();
            }

            // Calculate the maximum equation value
            if (!deque.isEmpty()) {
                int[] best = deque.peekFirst();

                long value = (long) x + y
                           + best[1] - best[0];

                answer = Math.max(answer, value);
            }

            // Maintain decreasing order of (y - x)
            while (!deque.isEmpty() &&
                   deque.peekLast()[1] - deque.peekLast()[0]
                   <= y - x) {
                deque.pollLast();
            }

            deque.offerLast(point);
        }

        return (int) answer;
    }
}
