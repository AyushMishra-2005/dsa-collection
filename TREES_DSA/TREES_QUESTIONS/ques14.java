/* Flatten Binary Tree to LinkedList--> LeetCode-114 */

package TREES_QUESTIONS;

class solution14{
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

    public void makeLinkedList(TreeNode root){
        if(root == null){
            return;
        }
        TreeNode node = root;
        while(node != null){
            TreeNode curr = node;
            if(curr.left != null){
                TreeNode ltSide = curr.left;
                TreeNode rtSide = curr.right;
                while(ltSide.right != null){
                    ltSide = ltSide.right;
                }
                ltSide.right = rtSide;
                curr.right = curr.left;
                curr.left = null;
            }
            node = node.right;
        }
    }
    
}
public class ques14 {
    
}







































