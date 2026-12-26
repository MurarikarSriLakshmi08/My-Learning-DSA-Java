
class Solution {
    private int maxRequests = 0;
    private int[] balance;

    public int maximumRequests(int n, int[][] requests) {
        balance = new int[n];
        dfs(requests, 0, 0);
        return maxRequests;
    }

    private void dfs(int[][] requests, int index, int count) {
        if (index == requests.length) {
            for (int value : balance) {
                if (value != 0) {
                    return;
                }
            }

            maxRequests = Math.max(maxRequests, count);
            return;
        }

        // Include this request
        int from = requests[index][0];
        int to = requests[index][1];

        balance[from]--;
        balance[to]++;

        dfs(requests, index + 1, count + 1);

        // Backtrack
        balance[from]++;
        balance[to]--;

        // Exclude this request
        dfs(requests, index + 1, count);
    }
}
