/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }

        return goodNodesH(root, root.val);
    }

    private int goodNodesH(TreeNode root, int maxInSubtree) {
        if (root == null) {
            return 0;
        }

        if (root.val >= maxInSubtree) {
            return 1 + goodNodesH(root.left, root.val) + goodNodesH(root.right, root.val);
        } else {
            return goodNodesH(root.left, maxInSubtree) + goodNodesH(root.right, maxInSubtree);
        }
    }
}
