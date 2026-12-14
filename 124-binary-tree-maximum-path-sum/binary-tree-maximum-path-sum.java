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
    public int helper(TreeNode root, int[] res){
        if(root == null){
            return 0;
        }

        int left = helper(root.left, res);
        int right = helper(root.right, res);

        res[0] = Math.max(res[0], Math.max(root.val, Math.max(root.val + left, Math.max(root.val+ right, left + root.val + right))));

        return Math.max(root.val, Math.max(left + root.val, right + root.val));
    }
    public int maxPathSum(TreeNode root) {
        int[] res = {Integer.MIN_VALUE};
        helper(root, res);
        return res[0];
    }
}