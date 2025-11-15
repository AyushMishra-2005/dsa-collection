/* Validate Binary Search Tree--> LeetCode - 98 */

package TREES_QUESTIONS;
class solution15{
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

        private TreeNode root;
        
        public boolean isValid(){
            return isValid(root, null, null);
        }
        private boolean isValid(TreeNode node, Integer low, Integer high){
            if(node == null){
                return true;
            }

            if(low != null && node.val <= low){
                return false;
            }

            if(high != null && node.val >= high){
                return false;
            }

            boolean leftTree = isValid(node.left, low, node.val);
            boolean rightTree = isValid(node.right, node.val, high);

            return leftTree && rightTree;
        }
    }
}
public class ques15 {
    public static void main(String[] args) {
        
    }
}

















































