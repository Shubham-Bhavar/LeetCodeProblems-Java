/*
 * Name: Shubham Bhavar
 * Problem: LeetCode 3884 - First Matching Character From Both Ends
 * Approach: Linear Search
 *
 * Steps:
 * 1. Calculate the string length.
 * 2. Iterate from index 0 to n-1.
 * 3. Compare s[i] with s[n-i-1].
 * 4. Return i if both characters match.
 * 5. Return -1 if no match is found.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
