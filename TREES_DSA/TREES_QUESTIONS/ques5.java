/* Binary Tree level order Traversal II--> Leet Code 107 */

package TREES_QUESTIONS;
import java.util.*;

class solution5{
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

    public List<List<Integer>> display(TreeNode root){
        List<List<Integer>> list = new ArrayList<>();
        if(root == null){
            return list;
        }

        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(qu.size() != 0){
            int size = qu.size();
            List<Integer> temp = new ArrayList<>();
            for(int i = 0; i<size; i++){
                TreeNode current = qu.remove();
                if(current.left != null){
                    qu.add(current.left);
                }
                if(current.right != null){
                    qu.add(current.right);
                }
                temp.add(current.val);
            }
            list.add(0, temp);
        }
        return list;
    }
}
public class ques5 {
    public static void main(String[] args) {
        
    }
}












































