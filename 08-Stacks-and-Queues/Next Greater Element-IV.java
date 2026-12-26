
import java.util.*;

class Solution {
    public int[] secondGreaterElement(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        Arrays.fill(ans, -1);

        Deque<Integer> first = new ArrayDeque<>();
        Deque<Integer> second = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            // Resolve second greater elements
            while (!second.isEmpty() &&
                   nums[second.peek()] < nums[i]) {
                ans[second.pop()] = nums[i];
            }

            // Move indices to the second stack
            Deque<Integer> temp = new ArrayDeque<>();

            while (!first.isEmpty() &&
                   nums[first.peek()] < nums[i]) {
                temp.push(first.pop());
            }

            while (!temp.isEmpty()) {
                second.push(temp.pop());
            }

            // Current index waits for its first greater element
            first.push(i);
        }

        return ans;
    }
}
