/*
 * LeetCode 4000 - Largest Integer With Given Digit Sum
 *
 * Approach: Greedy
 *
 * Place the largest possible digit (maximum 9)
 * at each position from left to right.
 *
 * Subtract each placed digit from the remaining sum.
 * If the required sum exceeds 9 * n, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int largestInteger(int n, int s) {
        if (s > 9 * n) {
            return -1;
        }

        if (s == 0) {
            return 0;
        }

        int result = 0;

        for (int i = 0; i < n; i++) {
            int digit = Math.min(s, 9);

            result = result * 10 + digit;
            s -= digit;
        }

        return result;
    }
}
