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
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        
        int max_width = Integer.MIN_VALUE;

        while (!q.isEmpty()) {
            int min = q.peek().idx;
            int size = q.size();
            int max = 0;

            for (int i = 0; i < size; i++) {
                Pair p = q.poll();

                max = p.idx;

                if (p.node.left != null) {
                    q.offer(new Pair (p.node.left, 2 * p.idx + 1));
                }

                if (p.node.right != null) {
                    q.offer(new Pair(p.node.right, 2 * p.idx + 2));
                }
            }

            max_width = Math.max(max_width, max - min + 1);
        }

        return max_width;
    }

    class Pair {
        TreeNode node;
        int idx;

        Pair (TreeNode node, int idx) {
            this.node = node;
            this.idx = idx;
        }
    }
}