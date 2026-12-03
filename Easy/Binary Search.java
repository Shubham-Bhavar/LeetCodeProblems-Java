
/*
 * Name: Shubham Bhavar
 * Problem: LeetCode 704 - Binary Search
 *
 * Approach:
 * Use Binary Search on a sorted array.
 *
 * Steps:
 * 1. Initialize left = 0 and right = nums.length - 1.
 * 2. Calculate the middle index.
 * 3. If nums[mid] == target, return mid.
 * 4. If nums[mid] > target, search the left half.
 * 5. Otherwise, search the right half.
 * 6. If target is not found, return -1.
 *
 * Time Complexity: O(log N)
 * Space Complexity: O(1)
 */

class Solution {
    public int search(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }
            else if (nums[mid] > target) {
                right = mid - 1;
            }
            else {
                left = mid + 1;
            }
        }

        return -1;
    }
}
