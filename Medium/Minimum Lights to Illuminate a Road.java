/*LeetCode 3964 – Minimum Lights to Illuminate a Road

**Approach:** Difference Array + Prefix Sum + Greedy

**Description:**
- Use a Difference Array to efficiently mark the coverage range of existing bulbs.
- Apply Prefix Sum to identify illuminated and unilluminated positions.
- Count consecutive dark positions and use a Greedy approach to calculate the minimum additional bulbs required.
- Each additional bulb covers up to three consecutive positions.
- Return the minimum number of additional bulbs needed to illuminate the entire road.

**Complexity Analysis:**
- Time Complexity: O(n) – Traversing the array twice.
- Space Complexity: O(n) – Using an auxiliary Difference Array.

**Key Concepts:** Difference Array, Prefix Sum, Greedy Algorithm.
*/

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark the coverage range of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int active = 0;
        int dark = 0;
        int ans = 0;

        // Calculate coverage using prefix sum
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                dark++;
            } else {
                ans += (dark + 2) / 3;
                dark = 0;
            }
        }

        // Handle remaining dark positions
        ans += (dark + 2) / 3;

        return ans;
    }
}
```
