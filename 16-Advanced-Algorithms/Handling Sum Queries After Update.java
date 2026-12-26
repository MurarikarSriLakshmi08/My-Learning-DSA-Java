
import java.util.*;

class Solution {
    int[] tree;
    boolean[] lazy;
    int n;

    public long[] handleQuery(int[] nums1, int[] nums2, int[][] queries) {
        n = nums1.length;

        tree = new int[4 * n];
        lazy = new boolean[4 * n];

        build(1, 0, n - 1, nums1);

        long sum = 0;

        for (int num : nums2) {
            sum += num;
        }

        List<Long> result = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                update(1, 0, n - 1, q[1], q[2]);
            } else if (q[0] == 2) {
                int ones = tree[1];
                sum += (long) ones * q[1];
            } else {
                result.add(sum);
            }
        }

        long[] answer = new long[result.size()];

        for (int i = 0; i < result.size(); i++) {
            answer[i] = result.get(i);
        }

        return answer;
    }

    private void build(int node, int start, int end, int[] nums) {
        if (start == end) {
            tree[node] = nums[start];
            return;
        }

        int mid = start + (end - start) / 2;

        build(node * 2, start, mid, nums);
        build(node * 2 + 1, mid + 1, end, nums);

        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }

    private void push(int node, int start, int end) {
        if (!lazy[node]) {
            return;
        }

        tree[node] = (end - start + 1) - tree[node];

        if (start != end) {
            lazy[node * 2] = !lazy[node * 2];
            lazy[node * 2 + 1] = !lazy[node * 2 + 1];
        }

        lazy[node] = false;
    }

    private void update(int node, int start, int end,
                        int left, int right) {

        push(node, start, end);

        if (start > right || end < left) {
            return;
        }

        if (left <= start && end <= right) {
            lazy[node] = !lazy[node];
            push(node, start, end);
            return;
        }

        int mid = start + (end - start) / 2;

        update(node * 2, start, mid, left, right);
        update(node * 2 + 1, mid + 1, end, left, right);

        tree[node] = tree[node * 2] + tree[node * 2 + 1];
    }
}
