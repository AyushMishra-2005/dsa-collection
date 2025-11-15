/* Diameter of a Binary Tree--> Leet Code 543 */

package TREES_QUESTIONS;
class solution10{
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
    static int Diameter = 0;
    public int height(){
        return height(root, Diameter);
    }
    int height(TreeNode node, int diameter){
        if(node == null){
            return 0;
        }

        int leftHeight = height(node.left, diameter);
        int rightHeight = height(node.right, diameter);
        diameter = leftHeight + rightHeight + 1;
        Diameter = Math.max(diameter, Diameter);
        return(Math.max(leftHeight, rightHeight)+1);
    }
}
public class ques10 {
    public static void main(String[] args) {

    }
}












































