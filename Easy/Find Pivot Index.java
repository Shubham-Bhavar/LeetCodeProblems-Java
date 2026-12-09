
/*
Problem: Find Pivot Index

Approach: Prefix Sum

Steps:
1. Calculate total sum.
2. Traverse the array.
3. Calculate right sum.
4. Compare left sum and right sum.
5. Return pivot index if both are equal.
6. Otherwise return -1.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int pivotIndex(int[] nums) {

        int totalSum = 0;
        int leftSum = 0;

        for(int num : nums) {
            totalSum += num;
        }

        for(int i = 0; i < nums.length; i++) {

            int rightSum = totalSum - leftSum - nums[i];

            if(leftSum == rightSum) {
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }
}
