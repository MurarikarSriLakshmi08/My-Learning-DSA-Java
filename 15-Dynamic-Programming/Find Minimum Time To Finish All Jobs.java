
import java.util.Arrays;

class Solution {
    private int[] jobs;
    private int k;

    public int minimumTimeRequired(int[] jobs, int k) {
        this.jobs = jobs;
        this.k = k;

        Arrays.sort(this.jobs);

        // Process largest jobs first.
        reverse(this.jobs);

        int left = this.jobs[0];
        int right = 0;

        for (int job : this.jobs) {
            right += job;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canFinish(0, new int[k], mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    private boolean canFinish(int index, int[] workloads, int limit) {
        if (index == jobs.length) {
            return true;
        }

        int job = jobs[index];

        for (int i = 0; i < k; i++) {
            if (workloads[i] + job > limit) {
                continue;
            }

            // Avoid trying workers with identical workloads.
            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (workloads[i] == workloads[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                continue;
            }

            workloads[i] += job;

            if (canFinish(index + 1, workloads, limit)) {
                return true;
            }

            workloads[i] -= job;

            // No need to try other empty workers.
            if (workloads[i] == 0) {
                break;
            }
        }

        return false;
    }

    private void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}
