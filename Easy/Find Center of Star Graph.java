/*
 * LeetCode 1791 - Find Center of Star Graph
 *
 * Approach: Graph
 *
 * The center node is present in every edge.
 * Therefore, compare the first two edges and find
 * their common node.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 */

class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}

/**Revision Notes:**
1. Pattern: Graph.
2. Star Graph has exactly one center node.
3. Center node appears in every edge.
4. Compare the first two edges to find the common node.
5. Time: O(1), Space: O(1).*/
