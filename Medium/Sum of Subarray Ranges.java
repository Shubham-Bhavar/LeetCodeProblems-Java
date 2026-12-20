
/*
 * LeetCode 2104: Sum of Subarray Ranges
 *
 * Approach:
 * Generate all possible subarrays.
 * Track minimum and maximum elements.
 * Add (maximum - minimum) to the answer.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 */

class Solution {
    public long subArrayRanges(int[] nums) {

        long sum = 0;

        for (int i = 0; i < nums.length; i++) {

            int min = nums[i];
            int max = nums[i];

            for (int j = i; j < nums.length; j++) {

                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);

                sum += max - min;
            }
        }

        return sum;
    }
}
