/* print the binary tree in Breadth first approach --- LeetCode 102 */

package TREES_QUESTIONS;
import java.util.*;
class solution{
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

    public List<List<Integer>> displayBFS(TreeNode root){
        List<List<Integer>> list = new ArrayList<>();
        if(root == null){
            return list;
        }
        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root);

        while(!qu.isEmpty()){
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
            list.add(temp);
        }
        return list;
    }
}
 
public class ques1 {
    public static void main(String[] args) {
        
    }
}













































