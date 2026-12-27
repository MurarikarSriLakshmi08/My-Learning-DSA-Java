
import java.util.*;

class Solution {
    public int scoreOfStudents(String s, int[] answers) {
        List<Integer> nums = new ArrayList<>();
        List<Character> ops = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                nums.add(c - '0');
            } else {
                ops.add(c);
            }
        }

        int n = nums.size();

        // Calculate the correct answer using normal precedence.
        int correct = 0;
        int product = nums.get(0);

        for (int i = 0; i < ops.size(); i++) {
            if (ops.get(i) == '*') {
                product *= nums.get(i + 1);
            } else {
                correct += product;
                product = nums.get(i + 1);
            }
        }
        correct += product;

        // dp[l][r] stores all possible values for nums[l...r].
        Set<Integer>[][] dp = new HashSet[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = new HashSet<>();
            dp[i][i].add(nums.get(i));
        }

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                dp[l][r] = new HashSet<>();

                for (int k = l; k < r; k++) {
                    for (int a : dp[l][k]) {
                        for (int b : dp[k + 1][r]) {
                            int value;

                            if (ops.get(k) == '+') {
                                value = a + b;
                            } else {
                                value = a * b;
                            }

                            if (value <= 1000) {
                                dp[l][r].add(value);
                            }
                        }
                    }
                }
            }
        }

        Set<Integer> possible = dp[0][n - 1];

        int score = 0;

        for (int answer : answers) {
            if (answer == correct) {
                score += 5;
            } else if (possible.contains(answer)) {
                score += 2;
            }
        }

        return score;
    }
}

