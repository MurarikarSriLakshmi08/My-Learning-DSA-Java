
import java.util.*;

class Solution {

    public List<String> restoreIpAddresses(String s) {

        List<String> result = new ArrayList<>();

        backtrack(s, 0, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(String s, int index, int parts,
                           List<String> current,
                           List<String> result) {

        // All four parts must be valid
        if (parts == 4) {
            if (index == s.length()) {
                result.add(String.join(".", current));
            }
            return;
        }

        // Try segment lengths 1, 2 and 3
        for (int len = 1; len <= 3; len++) {

            if (index + len > s.length()) {
                break;
            }

            String segment = s.substring(index, index + len);

            // No leading zeros
            if (segment.length() > 1 &&
                segment.charAt(0) == '0') {
                break;
            }

            int value = Integer.parseInt(segment);

            // Each segment must be between 0 and 255
            if (value > 255) {
                break;
            }

            current.add(segment);

            backtrack(s, index + len, parts + 1,
                      current, result);

            current.remove(current.size() - 1);
        }
    }
}
