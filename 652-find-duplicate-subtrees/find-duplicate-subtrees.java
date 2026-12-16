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
    public String helper(TreeNode root, HashMap<String, Integer> map, List<TreeNode> ans){
        if(root == null){
            return "#";
        }

        String left = helper(root.left, map, ans);
        String right = helper(root.right, map, ans);
        String curr = root.val + "," + left + "," + right;

        if(map.containsKey(curr) == false){
            map.put(curr, 1);
        } else{
            map.put(curr, map.get(curr)+1);
        }

        if(map.get(curr) == 2){
            ans.add(root);
        }

        return curr;
    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> ans = new ArrayList<>();
        HashMap<String, Integer> map = new HashMap<>();

        helper(root, map, ans);

        return ans;
    }
}