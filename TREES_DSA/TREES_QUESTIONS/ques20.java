/* Path sum--> LeetCode - 112 */

package TREES_QUESTIONS;
class solution20{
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

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return hasPathSumm(root,targetSum);
    }
    private boolean hasPathSumm(TreeNode node, int tar) {
        if(node == null){
            return false;
        }

        if(tar == node.val && node.left == null && node.right == null){
            return true;
        }
        
        boolean x = hasPathSumm(node.left, tar-node.val);
        
        boolean y = hasPathSumm(node.right, tar - node.val);

        return x || y;
    }

}
public class ques20 {
    public static void main(String[] args) {
        
    }
}
























