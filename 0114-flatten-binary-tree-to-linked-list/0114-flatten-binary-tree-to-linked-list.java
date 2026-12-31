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

    TreeNode[] prev = new TreeNode[1];
    public void flatten(TreeNode root) {
        
        if (root == null) return;
        flatten(root.right);
        flatten(root.left);

        root.right = prev[0];
        root.left = null;

        prev[0] = root;
    }
}