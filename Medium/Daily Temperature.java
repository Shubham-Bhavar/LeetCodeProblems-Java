
/*
 * LeetCode 739 - Daily Temperatures
 *
 * Problem:
 * Find the number of days to wait until a warmer
 * temperature for each day. If no warmer day exists,
 * store 0.
 *
 * Approach:
 * Monotonic Decreasing Stack
 *
 * Logic:
 * Store indexes in the stack.
 * When a warmer temperature is found, pop the previous
 * index and calculate the difference between indexes.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
        int[] ans = new int[n];

        // Store indexes of temperatures
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {

            // Find previous days with lower temperatures
            while (!st.isEmpty() &&
                   temperatures[i] > temperatures[st.peek()]) {

                int prev = st.pop();

                // Calculate waiting days
                ans[prev] = i - prev;
            }

            // Push current day's index
            st.push(i);
        }

        return ans;
    }
}
