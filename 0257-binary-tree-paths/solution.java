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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> al=new ArrayList<>();
        if(root==null){
            return al;
        }
        dfs(root,new ArrayList<>(),al);
        return al;
    }
    public void dfs(TreeNode root, ArrayList<Integer> currentpath,List<String> al){
        currentpath.add(root.val);
        if(root.left==null && root.right==null){
             StringBuilder sb = new StringBuilder();
            for (int i = 0; i < currentpath.size(); i++) {
                sb.append(currentpath.get(i));
                if (i < currentpath.size() - 1) {
                    sb.append("->");
                }
            }
            al.add(sb.toString());
        }else{
        if(root.left!=null){
            dfs(root.left,currentpath,al);
        }
        if(root.right!=null){
            dfs(root.right,currentpath,al);
        }
        }
        currentpath.remove(currentpath.size()-1);
    }
}
