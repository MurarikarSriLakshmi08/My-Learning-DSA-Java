
import java.util.*;

class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n, m;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();

        memo = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        int offset = 1000;

        if (memo[i][j][diff + offset] != null) {
            return memo[i][j][diff + offset];
        }

        boolean result = false;

        // Parse a number from s1.
        int num = 0;
        for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(k + 1, j, diff + num)) {
                result = true;
                break;
            }
        }

        // Parse a number from s2.
        num = 0;
        for (int k = j; !result && k < m &&
                Character.isDigit(s2.charAt(k)); k++) {
            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(i, k + 1, diff - num)) {
                result = true;
                break;
            }
        }

        // Match two literal characters.
        if (!result && diff == 0 && i < n && j < m &&
                Character.isLetter(s1.charAt(i)) &&
                Character.isLetter(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

            result = dfs(i + 1, j + 1, 0);
        }

        // Consume a literal character from s1.
        if (!result && diff < 0 && i < n &&
                Character.isLetter(s1.charAt(i))) {
            result = dfs(i + 1, j, diff + 1);
        }

        // Consume a literal character from s2.
        if (!result && diff > 0 && j < m &&
                Character.isLetter(s2.charAt(j))) {
            result = dfs(i, j + 1, diff - 1);
        }

        memo[i][j][diff + offset] = result;
        return result;
    }
}
