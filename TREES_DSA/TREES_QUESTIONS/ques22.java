/* Binary Tree Maximum Path Sum--> LeetCode - 124 */

package TREES_QUESTIONS;
class solution22{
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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        return maxPathSum(root, 0);
    }
    private int maxPathSum(TreeNode node, int sum) {
        if(node == null){
            return 0;
        }

        int value = node.val;
        int a = maxPathSum(node.left, sum);
        int b = maxPathSum(node.right, sum);
        int pathSum = value + a + b;
        maxSum = Math.max(pathSum, sum);

        sum = Math.max(a,b) + value;
        return sum;
    }
}
public class ques22 {
    
}













































