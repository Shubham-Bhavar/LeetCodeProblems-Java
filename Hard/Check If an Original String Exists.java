/*
 * LeetCode 2060: Check If an Original String Exists
 *
 * Approach:
 * Use DFS and Memoization to explore possible character counts.
 * Track both string indices and the difference in unmatched characters.
 * Match letters whenever possible.
 *
 * Time Complexity: O(n * m * D) states, with digit parsing per state
 * Space Complexity: O(n * m * D)
 */

class Solution {

    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (!visited.add(key)) {
            return false;
        }

        // Process digits in s1
        int num = 0;

        for (int p = i; p < s1.length()
                && Character.isDigit(s1.charAt(p)); p++) {

            num = num * 10 + s1.charAt(p) - '0';

            if (dfs(s1, s2, p + 1, j, diff + num)) {
                return true;
            }
        }

        // Process digits in s2
        num = 0;

        for (int p = j; p < s2.length()
                && Character.isDigit(s2.charAt(p)); p++) {

            num = num * 10 + s2.charAt(p) - '0';

            if (dfs(s1, s2, i, p + 1, diff - num)) {
                return true;
            }
        }

        // Match letters when counts are balanced
        if (diff == 0 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            return dfs(s1, s2, i + 1, j + 1, 0);
        }

        // Consume a letter from s2
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            return dfs(s1, s2, i, j + 1, diff - 1);
        }

        // Consume a letter from s1
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            return dfs(s1, s2, i + 1, j, diff + 1);
        }

        return false;
    }
}
