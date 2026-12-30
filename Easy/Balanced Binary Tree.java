```java
/*
 * LeetCode 110 - Balanced Binary Tree
 *
 * Approach: DFS + Recursion
 *
 * Check whether the height difference between the left and
 * right subtrees is at most 1 for every node.
 *
 * Return -1 if any subtree is unbalanced.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h)
 */

class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private int height(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        if (left == -1) return -1;

        int right = height(root.right);
        if (right == -1) return -1;

        if (Math.abs(left - right) > 1) {
            return -1;
        }

        return Math.max(left, right) + 1;
    }
}
```

/**Revision Notes:**
1. Pattern: DFS + Recursion.
2. Empty tree height = 0.
3. Calculate left and right subtree heights.
4. Difference greater than 1 means unbalanced.
5. Time: O(n), Space: O(h).*/
