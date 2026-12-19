
import java.util.*;

class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {

        if (source == target) {
            return 0;
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < routes.length; i++) {
            for (int stop : routes[i]) {
                map.computeIfAbsent(stop, k -> new ArrayList<>()).add(i);
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visitedStops = new HashSet<>();
        boolean[] visitedBuses = new boolean[routes.length];

        queue.offer(source);
        visitedStops.add(source);

        int buses = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();
            buses++;

            for (int i = 0; i < size; i++) {

                int stop = queue.poll();

                for (int bus : map.getOrDefault(stop, new ArrayList<>())) {

                    if (visitedBuses[bus]) {
                        continue;
                    }

                    visitedBuses[bus] = true;

                    for (int nextStop : routes[bus]) {

                        if (nextStop == target) {
                            return buses;
                        }

                        if (visitedStops.add(nextStop)) {
                            queue.offer(nextStop);
                        }
                    }
                }
            }
        }

        return -1;
    }
}
