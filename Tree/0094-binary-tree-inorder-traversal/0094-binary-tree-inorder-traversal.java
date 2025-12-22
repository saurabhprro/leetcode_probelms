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
    List<Integer> retList;
    public void inorderTraversalHelper(TreeNode root)
    {
        if(root == null) return;
        inorderTraversalHelper(root.left);
        retList.add(root.val);
        inorderTraversalHelper(root.right);
    }
    public List<Integer> inorderTraversal(TreeNode root) {
        retList = new ArrayList<>();
        inorderTraversalHelper(root);
        return retList;
    }
}