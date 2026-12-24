```java
/*
 * Problem: Maximum Depth of Binary Tree
 *
 * Description:
 * Given the root of a binary tree, find its maximum depth.
 * Maximum depth is the number of nodes along the longest
 * path from the root node to the farthest leaf node.
 *
 * Approach:
 * 1. If the current node is null, return 0.
 * 2. Find the depth of the left subtree.
 * 3. Find the depth of the right subtree.
 * 4. Return 1 plus the maximum of both depths.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(h), where h is tree height.
 */

class Solution {
    public int maxDepth(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return 1 + Math.max(left, right);
    }
}
```
