
/*
Problem: Minimum Average Difference

Approach: Prefix Sum

Steps:
1. Calculate total sum of the array.
2. Traverse each index.
3. Calculate left and right averages.
4. Find the minimum average difference.
5. Return the index with minimum difference.

Time Complexity: O(n)
Space Complexity: O(1)
*/

class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long totalSum = 0;
        long leftSum = 0;

        for(int num : nums) {
            totalSum += num;
        }

        long minDiff = Long.MAX_VALUE;
        int answer = 0;

        for(int i = 0; i < n; i++) {

            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;

            long rightAvg = (i == n - 1) ? 0 : rightSum / (n - i - 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if(diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
