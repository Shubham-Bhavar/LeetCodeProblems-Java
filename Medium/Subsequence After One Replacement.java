/*
 * Problem: Subsequence After One Replacement
 *
 * Approach: Two Pointers
 *
 * Description:
 * Check whether the required subsequence can be formed
 * using at most one character replacement.
 *
 * Steps:
 * 1. Use two pointers to track matching progress.
 * 2. Track normal matching and matching with replacement.
 * 3. Return true if the complete subsequence is matched.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int a = 0;
        int b = 0;

        for (int j = 0; j < t.length(); j++) {

            if (b < s.length() && s.charAt(b) == t.charAt(j)) {
                b++;
            }

            if (a < s.length()) {
                b = Math.max(b, a + 1);
            }

            if (a < s.length() && s.charAt(a) == t.charAt(j)) {
                a++;
            }
        }

        return b == s.length();
    }
}