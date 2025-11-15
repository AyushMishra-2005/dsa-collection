/* Lowest Common Ancestor of a Binary Tree--> LeetCode - 236 */

package TREES_QUESTIONS;
class solution16{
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

    private TreeNode root;
    public void getNode(TreeNode p, TreeNode q){
        getNode(root, p , q);
    }
    private TreeNode getNode(TreeNode node, TreeNode p , TreeNode q){
        if(node == null){
            return null;
        }
        if(node == p || node == q){
            return node;
        }

        TreeNode leftTree = getNode(node.left, p, q);
        TreeNode rightTree = getNode(node.right, p, q);

        if(leftTree != null && rightTree != null){
            return node;
        }

        if(leftTree == null){
            return rightTree;
        }else{
            return leftTree;
        }
    }
}
public class ques16 {
    public static void main(String[] args) {
        
    }
}





























