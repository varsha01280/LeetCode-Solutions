/**
// * Definition for a binary tree node.
*public class TreeNode {
*    int val;
*    TreeNode left;
*    TreeNode right;
*    TreeNode() {}
*    TreeNode(int val) { this.val = val; }
*    TreeNode(int val, TreeNode left, TreeNode right) {
*        this.val = val;
*        this.left = left;
*        this.right = right;
*    }
// *}
*/
class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        // flag = true means Left to Right, flag = false means Right to Left
        boolean leftToRight = true;

        while (!q.isEmpty()) {
            int size = q.size();
            ArrayList<Integer> al = new ArrayList<>();
            
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                
                // FIXED: Check flag to decide insert position
                if (leftToRight) {
                    al.add(curr.val); // Adds normally to the end
                } else {
                    al.add(0, curr.val); // Adds to the front (reverses the level)
                }

                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
            
            result.add(al);
            leftToRight = !leftToRight; // FIXED: Flip the flag for the next level
        }
        return result;
    }
}
