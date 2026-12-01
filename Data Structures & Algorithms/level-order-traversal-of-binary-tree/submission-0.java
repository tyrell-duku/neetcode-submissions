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
        List<List<Integer>> answer = new ArrayList<>();

        if (root == null) {
            return answer;
        }

        Queue<TreeNode> dq = new ArrayDeque<>();
        dq.add(root);

        while (dq.size() != 0) {
            int levelSize = dq.size();
            List<Integer> currentLevel = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = dq.poll();
                currentLevel.add(node.val);
                if (node.left != null) {
                    dq.add(node.left);
                } 

                if (node.right != null) {
                    dq.add(node.right);
                } 
            }

            answer.add(currentLevel);
        }

        return answer;
    }
}
