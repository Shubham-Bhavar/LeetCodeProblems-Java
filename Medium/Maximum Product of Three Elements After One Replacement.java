/*
 * Problem: Maximum Product of Three Elements After One Replacement
 *
 * Approach: Greedy
 *
 * Description:
 * Find the two largest absolute values in the array.
 * Replace one remaining element with 100000 to maximize
 * the product of three elements.
 *
 * Steps:
 * 1. Find the largest absolute value.
 * 2. Find the second largest absolute value.
 * 3. Multiply both values by 100000.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public long maxProduct(int[] nums) {

        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {
            long value = Math.abs((long) num);

            if (value > max1) {
                max2 = max1;
                max1 = value;
            } else if (value > max2) {
                max2 = value;
            }
        }

        return max1 * max2 * 100000L;
    }
}
