/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
}
*/

class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer> ls=new ArrayList<>();
        postordertraversal(root,ls);
        return ls;
    }
    public void postordertraversal(Node root, List<Integer> ls){
        if(root==null){
            return ;
        }
        for(Node child:root.children){
            postordertraversal(child,ls);
        }
        ls.add(root.val);
    }
}
