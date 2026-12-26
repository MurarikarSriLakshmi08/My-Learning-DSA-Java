
class Solution {

    public int minMovesToMakePalindrome(String s) {

        char[] chars = s.toCharArray();

        int left = 0;
        int right = chars.length - 1;
        int moves = 0;

        while (left < right) {

            if (chars[left] == chars[right]) {
                left++;
                right--;
                continue;
            }

            int k = right;

            while (k > left && chars[k] != chars[left]) {
                k--;
            }

            if (k == left) {
                // This character has no matching pair.
                // Move it one position toward the center.
                swap(chars, left, left + 1);
                moves++;
            } else {
                // Move the matching character to the right end.
                while (k < right) {
                    swap(chars, k, k + 1);
                    moves++;
                    k++;
                }

                left++;
                right--;
            }
        }

        return moves;
    }

    private void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
}
