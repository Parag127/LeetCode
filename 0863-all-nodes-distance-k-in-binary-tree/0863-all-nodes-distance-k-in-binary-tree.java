/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    
    public void markParent(TreeNode root, Map<TreeNode, TreeNode> parent_track) {
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode curr = q.poll();

            if (curr.left != null) {
                q.offer(curr.left);
                parent_track.put(curr.left, curr);
            }

            if (curr.right != null) {
                q.offer(curr.right);
                parent_track.put(curr.right, curr);
            }
        }
    }
    
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent_track = new HashMap<>();
        markParent(root, parent_track);

        Map<TreeNode, Boolean> visited = new HashMap<>();
        visited.put(target, true);

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(target);

        int level = 0;

        while (!q.isEmpty())  {

            if (level == k) break;
            level++;
            
            int size = q.size();

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                if (curr.left != null && visited.get(curr.left) == null) {
                    q.offer(curr.left);
                    visited.put(curr.left, true);
                }

                if (curr.right != null && visited.get(curr.right) == null) {
                    q.offer(curr.right);
                    visited.put(curr.right, true);
                }

                if (parent_track.get(curr) != null && visited.get(parent_track.get(curr)) == null) {
                    q.offer(parent_track.get(curr));
                    visited.put(parent_track.get(curr), true);
                }
            }
        }

        List<Integer> list = new ArrayList<>();

        while (!q.isEmpty()) {
            list.add(q.poll().val);
        }

        return list;
    }
}