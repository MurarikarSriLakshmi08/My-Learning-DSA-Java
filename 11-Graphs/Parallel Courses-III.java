
import java.util.*;

class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[n];
        int[] completion = new int[n];

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            completion[i] = time[i];
        }

        for (int[] relation : relations) {
            int u = relation[0] - 1;
            int v = relation[1] - 1;

            graph.get(u).add(v);
            indegree[v]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int answer = 0;

        while (!queue.isEmpty()) {
            int course = queue.poll();

            answer = Math.max(answer, completion[course]);

            for (int next : graph.get(course)) {
                completion[next] = Math.max(
                    completion[next],
                    completion[course] + time[next]
                );

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return answer;
    }
}
