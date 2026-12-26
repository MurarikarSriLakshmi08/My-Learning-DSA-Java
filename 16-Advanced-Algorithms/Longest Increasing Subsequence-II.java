
class Solution {
    int[] tree;
    int size;

    public int lengthOfLIS(int[] nums, int k) {
        size = 100001;
        tree = new int[4 * size];

        int ans = 0;

        for (int x : nums) {
            int best = query(1, 1, size, Math.max(1, x - k), x - 1);
            int current = best + 1;

            update(1, 1, size, x, current);

            ans = Math.max(ans, current);
        }

        return ans;
    }

    private int query(int node, int start, int end, int left, int right) {
        if (left > end || right < start) {
            return 0;
        }

        if (left <= start && end <= right) {
            return tree[node];
        }

        int mid = start + (end - start) / 2;

        int a = query(node * 2, start, mid, left, right);
        int b = query(node * 2 + 1, mid + 1, end, left, right);

        return Math.max(a, b);
    }

    private void update(int node, int start, int end, int index, int value) {
        if (start == end) {
            tree[node] = Math.max(tree[node], value);
            return;
        }

        int mid = start + (end - start) / 2;

        if (index <= mid) {
            update(node * 2, start, mid, index, value);
        } else {
            update(node * 2 + 1, mid + 1, end, index, value);
        }

        tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }
}
