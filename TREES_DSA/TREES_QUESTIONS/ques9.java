/* Symmetric Tree--> Leet Code 101 */
package TREES_QUESTIONS;
import java.util.*;

class solution9{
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

    public boolean check(TreeNode root){
        Queue<TreeNode> qu = new LinkedList<>();
        qu.add(root.left);
        qu.add(root.right);
        return getCheck(root, qu);
        
    }
    private boolean getCheck(TreeNode node, Queue<TreeNode> qu){
        while(!qu.isEmpty()){
            int size = qu.size();
           
            for(int i = 0; i<size/2; i++){
                TreeNode t1 = qu.remove();
                TreeNode t2 = qu.remove();
                if(t1 == null && t2 == null){
                    continue;
                }

                if(t1 == null || t2 == null){
                    return false;
                }
                
                if(t1.val != t2.val){
                    return false;
                }
                
                qu.add(t1.left);
                
                qu.add(t2.right);
                
                qu.add(t1.right);
                
                qu.add(t2.left);
                
            }
        }
        return true;
    }
}
public class ques9 {
    
}





































