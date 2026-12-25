/*
 * Problem: Bulb Switcher II
 *
 * Description:
 * There are n bulbs initially turned ON and four buttons
 * that toggle different groups of bulbs.
 * Given the number of presses, return the number of
 * different possible bulb configurations.
 *
 * Approach:
 * Use mathematical observations and button press parity.
 * Pressing the same button twice cancels its effect.
 * Therefore, only a limited number of unique configurations
 * are possible.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

class Solution {
    public int flipLights(int n, int presses) {

        if (presses == 0) return 1;

        if (n == 1) return 2;

        if (n == 2) {
            return presses == 1 ? 3 : 4;
        }

        if (presses == 1) return 4;

        if (presses == 2) return 7;

        return 8;
    }
}