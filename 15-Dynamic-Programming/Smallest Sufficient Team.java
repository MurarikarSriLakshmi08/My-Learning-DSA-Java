
import java.util.*;

class Solution {
    public int[] smallestSufficientTeam(
        String[] req_skills,
        List<List<String>> people
    ) {
        int n = req_skills.length;
        int m = people.size();

        Map<String, Integer> skillMap = new HashMap<>();

        for (int i = 0; i < n; i++) {
            skillMap.put(req_skills[i], i);
        }

        int total = 1 << n;

        List<Integer>[] dp = new List[total];

        dp[0] = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            int personMask = 0;

            for (String skill : people.get(i)) {
                personMask |= 1 << skillMap.get(skill);
            }

            if (personMask == 0) {
                continue;
            }

            for (int mask = total - 1; mask >= 0; mask--) {
                if (dp[mask] == null) {
                    continue;
                }

                int newMask = mask | personMask;

                if (newMask == mask) {
                    continue;
                }

                if (dp[newMask] == null ||
                    dp[newMask].size() > dp[mask].size() + 1) {

                    dp[newMask] = new ArrayList<>(dp[mask]);
                    dp[newMask].add(i);
                }
            }
        }

        return dp[total - 1].stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}
