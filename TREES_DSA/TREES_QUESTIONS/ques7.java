/* Binary Tree Right side view--> Leet Code 199 */

package TREES_QUESTIONS;
import java.util.*;

class solution7{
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

    public List<Integer> display(TreeNode root){
        List<Integer> list = new ArrayList<>();
        if(root == null){
            return list;
        }
        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(!qu.isEmpty()){
            int size = qu.size();
            for(int i = 0; i<size; i++){
                TreeNode current = qu.remove();
                if(i == 0){
                    list.add(current.val);
                } 
                if(current.right != null){
                    qu.add(current.right);
                }
                if(current.left != null){
                    qu.add(current.left);
                }
            }
        }
        return list;
    }
}
public class ques7 {
    public static void main(String[] args) {
        
    }
}




























