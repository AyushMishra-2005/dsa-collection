/* Sum root to leaf numbers--> LeetCode - 129 */

package TREES_QUESTIONS;
class solution21{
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
    int finalSum = 0;
    public int sumNumbers(TreeNode root) {
        sumNumbers(root, root.val);
        return finalSum;
    }
    private void sumNumbers(TreeNode node, int sum){
        if(node == null){
            finalSum += sum;
            return;
        }
        
        sumNumbers(node.left, (sum*10)+node.val);
        sumNumbers(node.left, (sum*10)+node.val);

    }
}
public class ques21 {
    
}


































