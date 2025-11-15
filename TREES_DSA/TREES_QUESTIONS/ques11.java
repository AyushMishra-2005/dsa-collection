/* Invert A Binary Tree--> Leet Code 226*/

package TREES_QUESTIONS;
class solution11{
    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public TreeNode invertTree(TreeNode node){
        if(node == null){
            return null;
        }

        TreeNode currNode = node;
        TreeNode leftNode = invertTree(node.left);
        TreeNode rightNode = invertTree(node.right);
        currNode.left = rightNode;
        currNode.right = leftNode;
        return node;
    }

}
public class ques11 {
    public static void main(String[] args) {
        
    }
}








































