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
    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<List<Integer>>();
        }
        List<List<Integer>> levelOrderList = new ArrayList<>();
        Queue<TreeNode> dq = new ArrayDeque<>();
        dq.add(root);
        while (!dq.isEmpty()) {
            List<Integer> currentLevel = new ArrayList<>();
            int dqSize = dq.size();
            for (int i = 0; i < dqSize; i++) {
                TreeNode node = dq.poll();
                currentLevel.add(node.val);
                if (node.left != null) {
                    dq.add(node.left);
                }

                if (node.right != null) {
                    dq.add(node.right);
                }
            }
            levelOrderList.add(currentLevel);
        }
        return levelOrderList;

    }
}
