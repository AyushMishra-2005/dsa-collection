/* Maximum depth of a binary Tree--> Leet code 104 */

package TREES_QUESTIONS;
class solution12{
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

    public int getMax(TreeNode root){
        return getMax(root, 0);
    }
    private int getMax(TreeNode node, int lev){
        if(node == null){
            return 0;
        }

        int x = getMax(node.left, lev);
        int y = getMax(node.right, lev);
        return (Math.max(x, y) + 1);
    }
}
public class ques12 {
    
}




































