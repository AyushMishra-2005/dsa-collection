package TREES_QUESTIONS;
import java.util.*;

class solution3{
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

    public int findNext(TreeNode root,int value){
        if(root == null){
            return -1;
        }

        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(!qu.isEmpty()){
            int size = qu.size();
            for(int i = 0; i<size; i++){
                TreeNode current = qu.remove();
                if(current.left != null){
                    qu.add(current.left);
                }   
                if(current.right != null){
                    qu.add(current.right);
                }
                if(current.val == value){
                    return qu.peek().val;
                }
            }
        }

        return -1;
    }
}
public class ques3 {
    
}
