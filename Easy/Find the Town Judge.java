```java
/*
 * LeetCode 997 - Find the Town Judge
 *
 * Approach: Graph - In-Degree and Out-Degree
 *
 * The Town Judge trusts nobody and is trusted by
 * all other people.
 *
 * We use an array to calculate the trust score:
 * - Decrease score of the person who trusts.
 * - Increase score of the person being trusted.
 *
 * The judge's score must be n - 1.
 *
 * Time Complexity: O(n + E)
 * Space Complexity: O(n)
 */

class Solution {
    public int findJudge(int n, int[][] trust) {
        int[] degree = new int[n + 1];

        for (int[] t : trust) {
            degree[t[0]]--;
            degree[t[1]]++;
        }

        for (int i = 1; i <= n; i++) {
            if (degree[i] == n - 1) {
                return i;
            }
        }

        return -1;
    }
}
```

/**Revision Notes:**
1. Pattern: Graph – Degree Counting.
2. `degree[a]--` means person `a` trusts someone.
3. `degree[b]++` means person `b` is trusted.
4. Judge's score must be `n - 1`.
5. Time: O(n + E), Space: O(n).*/
