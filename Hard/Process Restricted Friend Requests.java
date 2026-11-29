
/*
 * LeetCode 2076: Process Restricted Friend Requests
 *
 * Approach: Disjoint Set Union (DSU)
 *
 * 1. Initially, every person belongs to a separate group.
 * 2. For each request, find both group leaders.
 * 3. Check whether merging these groups violates
 *    any restriction.
 * 4. If restricted, reject the request.
 * 5. Otherwise, merge both groups.
 *
 * Time Complexity: O((R + Q) * (N + log N))
 * Space Complexity: O(N + R)
 */

class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            if (u == v) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] r : restrictions) {
                int x = find(r[0]);
                int y = find(r[1]);

                if ((x == u && y == v) ||
                    (x == v && y == u)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }
}
