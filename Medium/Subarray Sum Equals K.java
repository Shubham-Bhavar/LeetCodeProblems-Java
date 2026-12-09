
/*
Problem: Subarray Sum Equals K

Approach: Prefix Sum + HashMap

Steps:
1. Calculate running prefix sum.
2. Find needed = sum - k.
3. Check how many times needed exists in HashMap.
4. Add its frequency to count.
5. Store current sum frequency.
6. Return count.

Time Complexity: O(n)
Space Complexity: O(n)
*/

import java.util.HashMap;

class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for(int num : nums) {

            sum += num;

            int needed = sum - k;

            count += map.getOrDefault(needed, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
