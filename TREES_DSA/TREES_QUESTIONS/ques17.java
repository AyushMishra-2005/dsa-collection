/* Kth smallest element in a BST--> LeetCode - 230 */
package TREES_QUESTIONS;

class solution17{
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

    int count = 0;
    private TreeNode getElement(TreeNode node, int k){
        if(node == null){
            return null;
        }

        TreeNode ltNode = getElement(node.left, k);
        if(ltNode != null){
            return ltNode;
        }
        count++;
        if(count == k){
            return node;
        }
        
        return getElement(node.right, k);
    }
    public int kthSmallest(TreeNode root, int k) {
        TreeNode node = getElement(root,k);
        if(node != null){
            return node.val;
        }
        return 0;
    }
}
public class ques17 {
    public static void main(String[] args) {
        
    }
}




































