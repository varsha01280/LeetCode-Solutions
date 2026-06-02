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
    public boolean isSymmetric(TreeNode root) {
        TreeNode left=root.left;
        TreeNode right=root.right;
        return symmetric(left,right);
    }
    public boolean symmetric(TreeNode p,TreeNode q){
        if(p!=null&&q!=null && p.val==q.val){
            return symmetric(p.left,q.right)&&symmetric(q.left,p.right);
        }
        else if(p==null&&q==null){
            return true;
        }
        return false;
    }
}
