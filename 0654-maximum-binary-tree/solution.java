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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(nums,0,nums.length-1);
    }
    public int max(int[] nums,int left, int right){
        int index=left;
        for(int i=left;i<=right;i++){
            if(nums[i]>nums[index]){
                index=i;
            }
        }
        return index;
    }
    public TreeNode build(int[] nums, int left, int right){
        if(left>right){
            return null;
        }
        int currentMax=max(nums,left,right);
        TreeNode root=new TreeNode(nums[currentMax]);
        root.left=build(nums,left,currentMax-1);
        root.right=build(nums,currentMax+1,right);
        return root;
    }
}
