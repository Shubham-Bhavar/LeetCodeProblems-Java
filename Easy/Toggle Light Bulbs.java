/*
 * LeetCode 3842 - Toggle Light Bulbs
 *
 * Approach: Boolean Array
 * Toggle each bulb's state. If it is ON, turn it OFF;
 * otherwise, turn it ON. Finally, collect all ON bulbs
 * in ascending order.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) - fixed-size array
 */

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];

        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}
```
