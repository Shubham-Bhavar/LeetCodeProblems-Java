/*
 * Problem: 1992. Find All Groups of Farmland
 *
 * Approach: Matrix Traversal
 *
 * Description:
 * Find each rectangular farmland group and return
 * its top-left and bottom-right coordinates.
 *
 * Steps:
 * 1. Traverse the matrix using nested loops.
 * 2. If an unvisited farmland cell (1) is found,
 *    consider it the top-left corner.
 * 3. Find the bottom row (r) and right column (c).
 * 4. Mark all cells in that rectangle as visited.
 * 5. Store [topRow, leftColumn, bottomRow, rightColumn].
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1 && !visited[i][j]) {

                    int r = i;
                    int c = j;

                    // Find bottom row
                    while (r + 1 < m && land[r + 1][j] == 1) {
                        r++;
                    }

                    // Find right column
                    while (c + 1 < n && land[i][c + 1] == 1) {
                        c++;
                    }

                    // Mark farmland cells as visited
                    for (int x = i; x <= r; x++) {
                        for (int y = j; y <= c; y++) {
                            visited[x][y] = true;
                        }
                    }

                    // Store rectangle coordinates
                    ans.add(new int[]{i, j, r, c});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
```
