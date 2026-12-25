
import java.util.*;

class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        long sum = 0;

        for (int num : target) {
            maxHeap.offer((long) num);
            sum += num;
        }

        while (true) {
            long largest = maxHeap.poll();
            long rest = sum - largest;

            if (largest == 1 || rest == 1) {
                return true;
            }

            if (rest == 0 || largest <= rest) {
                return false;
            }

            long previous = largest % rest;

            if (previous == 0) {
                return false;
            }

            sum = rest + previous;
            maxHeap.offer(previous);
        }
    }
}
