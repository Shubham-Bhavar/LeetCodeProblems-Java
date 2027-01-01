/*
 * LeetCode 278 - First Bad Version
 *
 * Approach: Binary Search
 *
 * Find the first bad version using Binary Search.
 *
 * If mid is a bad version, search the left half.
 * If mid is a good version, search the right half.
 *
 * Use a safe midpoint formula to avoid integer overflow.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int l = 1, h = n;

        while (l < h) {
            int mid = l + (h - l) / 2;

            if (isBadVersion(mid)) {
                h = mid;
            } else {
                l = mid + 1;
            }
        }

        return l;
    }
}
