/*
 * Problem: Count Fertile Pyramids in a Land
 *
 * Approach: Dynamic Programming
 *
 * Steps:
 * 1. Traverse bottom to top for normal pyramids.
 * 2. Calculate DP using three cells below.
 * 3. Count dp[i][j] - 1.
 * 4. Traverse top to bottom for inverse pyramids.
 * 5. Return total count.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int count = 0;
        int[][] dp = new int[m][n];

        // Normal pyramids
        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j + 1 < n) {

                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        // Inverse pyramids
        dp = new int[m][n];

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j + 1 < n) {

                        dp[i][j] += Math.min(
                            dp[i - 1][j - 1],
                            Math.min(
                                dp[i - 1][j],
                                dp[i - 1][j + 1]
                            )
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
