/*
 * Problem: Maximum Average Subarray I
 *
 * Approach: Fixed Size Sliding Window
 *
 * Description:
 * Find the maximum average of any contiguous
 * subarray having exactly k elements.
 *
 * Steps:
 * 1. Calculate the sum of the first k elements.
 * 2. Store it as the maximum sum.
 * 3. Slide the window by removing the previous element
 *    and adding the next element.
 * 4. Update the maximum sum.
 * 5. Return maximum sum divided by k.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int sum = 0;

        // Calculate first window sum
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {

            sum = sum - nums[i - k];
            sum = sum + nums[i];

            maxSum = Math.max(maxSum, sum);
        }

        return (double) maxSum / k;
    }
}
