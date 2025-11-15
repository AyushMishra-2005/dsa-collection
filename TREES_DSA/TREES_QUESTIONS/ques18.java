/* Construct binary Tree from preorder and inorder traversal--> LeetCode - 105 */

package TREES_QUESTIONS;
import java.util.Arrays;
class solution18{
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
    
    public TreeNode buildTree(int[] preorder, int[] inorder){
        if(preorder.length == 0){
            return null;
        }
        int idx = 0;
        while(inorder[idx] != preorder[0]){
            idx++;
        }
        TreeNode root = new TreeNode(preorder[0]);

        int[] ltpre = Arrays.copyOfRange(preorder, 1, idx+1);
        int[] rtpre = Arrays.copyOfRange(preorder, idx+1, preorder.length);
        int[] ltin = Arrays.copyOfRange(inorder, 0, idx+1);
        int[] rtin = Arrays.copyOfRange(inorder, idx+1, inorder.length);

        root.left = buildTree(ltpre, ltin);
        root.right = buildTree(rtpre, rtin);
        return root;
    }
}
public class ques18 {
    public static void main(String[] args) {
        
    }
}












































