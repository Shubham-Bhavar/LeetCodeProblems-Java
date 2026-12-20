
/*
 * LeetCode 455: Assign Cookies
 *
 * Approach:
 * Sort both arrays.
 * Use two pointers to match children with cookies.
 * Give the smallest suitable cookie to each child.
 *
 * Time Complexity: O(n log n + m log m)
 * Space Complexity: O(1) auxiliary space
 */

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0;
        int j = 0;

        while (i < g.length && j < s.length) {

            if (s[j] >= g[i]) {
                i++;
            }

            j++;
        }

        return i;
    }
}
