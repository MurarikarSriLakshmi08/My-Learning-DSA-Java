
class Solution {
    private java.util.PriorityQueue<Integer> small =
        new java.util.PriorityQueue<>(
            java.util.Collections.reverseOrder()
        );

    private java.util.PriorityQueue<Integer> large =
        new java.util.PriorityQueue<>();

    private java.util.Map<Integer, Integer> delayed =
        new java.util.HashMap<>();

    private int smallSize = 0;
    private int largeSize = 0;

    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        double[] result = new double[n - k + 1];

        for (int i = 0; i < k; i++) {
            addNum(nums[i]);
        }

        result[0] = getMedian(k);

        for (int i = k; i < n; i++) {
            addNum(nums[i]);
            removeNum(nums[i - k]);

            result[i - k + 1] = getMedian(k);
        }

        return result;
    }

    private void addNum(int num) {
        if (small.isEmpty() || num <= small.peek()) {
            small.offer(num);
            smallSize++;
        } else {
            large.offer(num);
            largeSize++;
        }

        balance();
    }

    private void removeNum(int num) {
        delayed.put(num, delayed.getOrDefault(num, 0) + 1);

        if (num <= small.peek()) {
            smallSize--;

            if (num == small.peek()) {
                prune(small);
            }
        } else {
            largeSize--;

            if (!large.isEmpty() && num == large.peek()) {
                prune(large);
            }
        }

        balance();
    }

    private void balance() {
        if (smallSize > largeSize + 1) {
            large.offer(small.poll());
            smallSize--;
            largeSize++;
            prune(small);
        } else if (smallSize < largeSize) {
            small.offer(large.poll());
            smallSize++;
            largeSize--;
            prune(large);
        }
    }

    private void prune(
        java.util.PriorityQueue<Integer> heap
    ) {
        while (!heap.isEmpty()) {
            int num = heap.peek();

            if (!delayed.containsKey(num)) {
                break;
            }

            heap.poll();

            int count = delayed.get(num);

            if (count == 1) {
                delayed.remove(num);
            } else {
                delayed.put(num, count - 1);
            }
        }
    }

    private double getMedian(int k) {
        if (k % 2 == 1) {
            return small.peek();
        }

        return ((long) small.peek() + large.peek()) / 2.0;
    }
}
