
import java.util.*;

class Solution {

    public int[] minInterval(int[][] intervals, int[] queries) {

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int n = queries.length;
        int[] answer = new int[n];

        int[][] sortedQueries = new int[n][2];

        for (int i = 0; i < n; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        Arrays.sort(sortedQueries,
                (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[0], b[0])
        );

        int index = 0;

        for (int[] query : sortedQueries) {

            int value = query[0];
            int originalIndex = query[1];

            while (index < intervals.length &&
                    intervals[index][0] <= value) {

                int left = intervals[index][0];
                int right = intervals[index][1];

                int length = right - left + 1;

                pq.offer(new int[]{length, right});
                index++;
            }

            while (!pq.isEmpty() && pq.peek()[1] < value) {
                pq.poll();
            }

            answer[originalIndex] = pq.isEmpty()
                    ? -1
                    : pq.peek()[0];
        }

        return answer;
    }
}
