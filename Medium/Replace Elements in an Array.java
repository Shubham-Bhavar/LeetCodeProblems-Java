/*
 * Problem: 2295. Replace Elements in an Array
 *
 * Approach: HashMap (Element -> Index)
 *
 * Description:
 * Store each array element with its index in a HashMap.
 * For every operation:
 * 1. Get the index of oldVal from the HashMap.
 * 2. Replace nums[index] with newVal.
 * 3. Remove oldVal from the HashMap.
 * 4. Store newVal with the same index.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 *
 * n = nums.length
 * m = operations.length
 */

import java.util.HashMap;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store elements with their indices
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Process replacement operations
        for (int[] op : operations) {

            int oldVal = op[0];
            int newVal = op[1];

            int index = map.get(oldVal);

            nums[index] = newVal;

            map.remove(oldVal);
            map.put(newVal, index);
        }

        return nums;
    }
}
