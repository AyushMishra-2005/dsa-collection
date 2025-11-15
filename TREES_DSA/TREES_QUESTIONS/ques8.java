/* Cousins in Binary Tree--> Leet Code 993 */

package TREES_QUESTIONS;

class solution8{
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

    private int Getlevel(TreeNode node,TreeNode temp, int level){
        if(node == null){
            return 0;
        }
        if(node == temp){
            return level;
        }

        int l = Getlevel(node.left, temp, level+1);
        if(l != 0){
            return l;
        }
        return Getlevel(node.right, temp, level+1);
    }


    private TreeNode findNode(TreeNode node , int value){
        if(node == null){
            return null;
        }
        if(node.val == value){
            return node;
        }
        TreeNode temp = findNode(node.left, value);
        if(temp != null){
            return temp;
        }
        return findNode(node.right, value);
    }

    private boolean CheckSibling(TreeNode node,TreeNode x, TreeNode y){
        if(node == null){
            return false;
        }
        
        return ((node.left == x && node.right == y) || (node.left == y && node.right == x) || CheckSibling(node.left, x, y) || CheckSibling(node.right, x, y));
    }

    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode v1 = findNode(root, x);
        TreeNode v2 = findNode(root, y);
        return (Getlevel(root, v1, 0) == Getlevel(root, v2, 0)) && !CheckSibling(root ,v1, v2);
    }

}
public class ques8 {
    
}












































