/* Average of levels in Binary Tree--> Leet Code 637 */

package TREES_QUESTIONS;
import java.util.*;

class solution2{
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

    public List<Integer> averageLevel(TreeNode root){
        List<Integer> list = new ArrayList<>();
        if(root == null){
            return list;
        }

        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(!qu.isEmpty()){
            int size = qu.size();
            int sum = 0;
            for(int i = 0; i<size; i++){
                TreeNode current = qu.remove();
                if(current.left != null){
                    qu.add(current.left);
                }
                if(current.right != null){
                    qu.add(current.right);
                }
                sum = sum + current.val;
            }
            list.add(sum/size);
        }
        return list;

    }
    
}
public class ques2 {
    public static void main(String[] args) {
        
    }
}














