
import java.util.*;

class Solution {
    public int scheduleCourse(int[][] courses) {

        // Sort by deadline
        Arrays.sort(courses, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        // Max Heap: longest duration at the top
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        int totalTime = 0;

        for (int[] course : courses) {

            int duration = course[0];
            int deadline = course[1];

            totalTime += duration;
            maxHeap.offer(duration);

            // Remove the longest course if deadline is exceeded
            if (totalTime > deadline) {
                totalTime -= maxHeap.poll();
            }
        }

        return maxHeap.size();
    }
}
