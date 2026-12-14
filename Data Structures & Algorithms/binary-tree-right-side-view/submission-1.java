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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> nodeQ = new ArrayDeque<>();
        List<Integer> rsv = new ArrayList<>();
        if (root == null) {
            return rsv;
        }

        // Add root to queue
        nodeQ.offer(root);

        while (!nodeQ.isEmpty()) {
           int levelSize = nodeQ.size();
           for (int i = 0; i < levelSize; i++) {
            TreeNode n = nodeQ.poll();
            if (i == levelSize - 1) {
                // Add to list
                rsv.add(n.val);
            }

            if (n.left != null) {
                nodeQ.offer(n.left);
            }

            if (n.right != null) {
                nodeQ.offer(n.right);
            }
           }
        }

        return rsv;
    }
}
