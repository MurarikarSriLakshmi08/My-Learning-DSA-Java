
import java.util.*;

class Solution {
    int[] tree;
    int size;

    public int[] maximumSumQueries(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums1.length;
        int m = queries.length;

        // Store points: [nums1, nums2]
        int[][] points = new int[n][2];

        for (int i = 0; i < n; i++) {
            points[i][0] = nums1[i];
            points[i][1] = nums2[i];
        }

        // Sort points by nums1 descending
        Arrays.sort(points, (a, b) ->
            Integer.compare(b[0], a[0])
        );

        // Store queries: [x, y, originalIndex]
        int[][] sortedQueries = new int[m][3];

        for (int i = 0; i < m; i++) {
            sortedQueries[i][0] = queries[i][0];
            sortedQueries[i][1] = queries[i][1];
            sortedQueries[i][2] = i;
        }

        // Sort queries by x descending
        Arrays.sort(sortedQueries, (a, b) ->
            Integer.compare(b[0], a[0])
        );

        // Coordinate compression of nums2
        int[] values = nums2.clone();
        Arrays.sort(values);

        int unique = 0;

        for (int value : values) {
            if (unique == 0 || values[unique - 1] != value) {
                values[unique++] = value;
            }
        }

        size = 1;
        while (size < unique) {
            size *= 2;
        }

        tree = new int[2 * size];
        Arrays.fill(tree, -1);

        int[] answer = new int[m];
        int p = 0;

        for (int[] q : sortedQueries) {
            int x = q[0];
            int y = q[1];
            int index = q[2];

            // Insert all eligible points
            while (p < n && points[p][0] >= x) {
                int yValue = points[p][1];
                int sum = points[p][0] + points[p][1];

                int pos = Arrays.binarySearch(
                    values, 0, unique, yValue
                );

                update(pos, sum);
                p++;
            }

            // Find first compressed value >= y
            int left = lowerBound(values, unique, y);

            if (left == unique) {
                answer[index] = -1;
            } else {
                answer[index] = query(left, unique - 1);
            }
        }

        return answer;
    }

    private int lowerBound(int[] arr, int length, int target) {
        int low = 0;
        int high = length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    private void update(int pos, int value) {
        pos += size;
        tree[pos] = Math.max(tree[pos], value);

        while (pos > 1) {
            pos /= 2;
            tree[pos] = Math.max(
                tree[pos * 2],
                tree[pos * 2 + 1]
            );
        }
    }

    private int query(int left, int right) {
        left += size;
        right += size;

        int result = -1;

        while (left <= right) {
            if ((left & 1) == 1) {
                result = Math.max(result, tree[left]);
                left++;
            }

            if ((right & 1) == 0) {
                result = Math.max(result, tree[right]);
                right--;
            }

            left /= 2;
            right /= 2;
        }

        return result;
    }
}
