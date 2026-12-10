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
    public boolean checkTree(TreeNode root) {
        flag = true;
        Tree(root);
        return flag;
    }

    public boolean flag = true;

    public void Tree (TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) return;

        int child = 0;

        if (root.left != null) {
            child += root.left.val;
        }

        if (root.right != null) {
            child += root.right.val;
        }

        if (child > root.val || child < root.val){
            flag = false;
            return;
        }

        Tree(root.left);
        Tree(root.right);
    }
}