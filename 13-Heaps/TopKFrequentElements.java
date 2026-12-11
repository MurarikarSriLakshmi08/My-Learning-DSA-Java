
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> frequency = new HashMap<>();

        // Count frequency of each element
        for (int num : nums) {
            frequency.put(num,
                frequency.getOrDefault(num, 0) + 1);
        }

        // Min Heap based on frequency
        PriorityQueue<Integer> heap =
            new PriorityQueue<>(
                (a, b) -> frequency.get(a) - frequency.get(b)
            );

        // Maintain only k frequent elements
        for (int num : frequency.keySet()) {
            heap.offer(num);

            if (heap.size() > k) {
                heap.poll();
            }
        }

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = heap.poll();
        }

        return result;
    }
}
