```java
/*
 * Problem: 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 *
 * Approach: Prefix and Suffix DP
 *
 * Description:
 * Find the longest continuous non-decreasing subarray
 * after replacing at most one element.
 *
 * Steps:
 * 1. left[i] stores the longest non-decreasing
 *    subarray ending at index i.
 * 2. right[i] stores the longest non-decreasing
 *    subarray starting at index i.
 * 3. Try replacing each element.
 * 4. If nums[i-1] <= nums[i+1], both sides can
 *    be connected through the replaced element.
 * 5. Update the maximum answer.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        // Calculate non-decreasing lengths from left
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate non-decreasing lengths from right
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int maxLen = 1;

        // Find the longest existing subarray
        for (int len : left) {
            maxLen = Math.max(maxLen, len);
        }

        // One replacement can extend a run by one
        int ans = Math.min(n, maxLen + 1);

        // Try connecting left and right subarrays
        for (int i = 1; i < n - 1; i++) {
            if (nums[i - 1] <= nums[i + 1]) {
                int len = left[i - 1] + 1 + right[i + 1];
                ans = Math.max(ans, len);
            }
        }

        return ans;
    }
}
```
