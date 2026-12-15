/*
 * Problem: 496. Next Greater Element I
 *
 * Approach: Monotonic Stack + HashMap
 *
 * Description:
 * Find the next greater element for every number
 * in nums1 by processing nums2.
 *
 * Steps:
 * 1. Traverse nums2.
 * 2. If current number is greater than stack top,
 *    pop the stack and store the mapping.
 * 3. Push the current number.
 * 4. For remaining stack elements, next greater = -1.
 * 5. Build the answer using the HashMap.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 */

import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums2) {

            while (!stack.isEmpty() && num > stack.peek()) {
                map.put(stack.pop(), num);
            }

            stack.push(num);
        }

        int[] ans = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {
            ans[i] = map.getOrDefault(nums1[i], -1);
        }

        return ans;
    }
}