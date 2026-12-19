
/*
 * LeetCode 1961: Check If String Is a Prefix of Array
 *
 * Approach:
 * Use StringBuilder to concatenate words one by one.
 * Compare the combined string with the given string.
 * If both match, return true.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb = new StringBuilder();

        for (String word : words) {

            sb.append(word);

            if (sb.length() > s.length()) {
                return false;
            }

            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
        }

        return false;
    }
}
