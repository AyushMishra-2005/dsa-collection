/* Path Exist in Binary Tree from root to leaf */

package TREES_QUESTIONS;
class solution23{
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
    public boolean findPath(TreeNode root, int[] arr){
        return findPathh(root, arr, 0);
    }
    private boolean findPathh(TreeNode node, int[] arr, int i){
        if(node == null){
            return false;
        }  

        if(i>=arr.length || node.val != arr[i]){
            return false;
        }

        if( node.left == null && node.right == null && node.val == arr[arr.length-1]){
            return true;
        }
 
        i++;
        boolean a = findPathh(node.left, arr, i);
        boolean b = findPathh(node.right, arr, i);

        return a || b;
    }
}
public class ques23 {
    
}







































