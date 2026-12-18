
/*
 * LeetCode 3500: Minimum Cost to Divide Array Into Subarrays
 *
 * Approach:
 * Use Prefix Sum to calculate range sums efficiently.
 * Use Dynamic Programming to find the minimum cost.
 * Try every possible subarray and choose the minimum result.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n)
 */

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Build prefix sums for both arrays
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // dp[i] stores minimum cost from index i to the end
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);

        dp[n] = 0;

        // Calculate minimum cost using DP
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {

                long currentCost =
                    prefixNums[j + 1] *
                    (prefixCost[j + 1] - prefixCost[i])
                    + (long) k * (prefixCost[n] - prefixCost[i])
                    + dp[j + 1];

                // Update minimum cost
                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}
