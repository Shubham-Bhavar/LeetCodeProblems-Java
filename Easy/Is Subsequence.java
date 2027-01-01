```java
/*
 * LeetCode 392 - Is Subsequence
 *
 * Approach: Two Pointers
 *
 * Use two pointers to compare characters of both strings.
 * If characters match, move the pointer of string s.
 * Always move the pointer of string t.
 *
 * If all characters of s are matched in the same order,
 * return true; otherwise, return false.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        return i == s.length();
    }
}
```
