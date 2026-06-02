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
    public List<Integer> rightSideView(TreeNode root) {
        
        ArrayList<Integer> result= new ArrayList<>();
        //ArrayList<Integer> al=new ArrayList<>();
        rightSide(root,result,0);
	    return result;
	}
	
	public void rightSide(TreeNode root,List<Integer> result,int index){
		if(root==null){
				return;
		}
		if(result.size()==index){
             result.add(root.val);
        }
		rightSide(root.right,result,index+1);
        rightSide(root.left,result,index+1);
		
        
    }
}
