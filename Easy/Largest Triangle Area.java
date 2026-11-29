
/*
 * LeetCode 812: Largest Triangle Area
 *
 * Approach: Brute Force
 *
 * 1. Select every possible combination of 3 points.
 * 2. Calculate triangle area using the coordinate formula.
 * 3. Store the maximum area.
 *
 * Time Complexity: O(n^3)
 * Space Complexity: O(1)
 */

class Solution {
    public double largestTriangleArea(int[][] points) {
        double maxArea = 0;
        int n = points.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {

                    int x1 = points[i][0];
                    int y1 = points[i][1];

                    int x2 = points[j][0];
                    int y2 = points[j][1];

                    int x3 = points[k][0];
                    int y3 = points[k][1];

                    double area = Math.abs(
                        x1 * (y2 - y3) +
                        x2 * (y3 - y1) +
                        x3 * (y1 - y2)
                    ) / 2.0;

                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }
}
