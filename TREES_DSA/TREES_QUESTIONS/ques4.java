/* Binary Tree Ziczac Level order Traversal--> Leet Code 103 */

package TREES_QUESTIONS;
import java.util.*;
class solution4{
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

    public List<List<Integer>> Ziczac(TreeNode root){
        List<List<Integer>> list = new ArrayList<>();
        if(root == null){
            return list;
        }
        Deque<TreeNode> qu = new LinkedList<>();
        qu.add(root);
        boolean bol = true;
        while(!qu.isEmpty()){
            int size = qu.size();
            List<Integer> temp = new ArrayList<>();
            for(int i = 0; i<size; i++){
                if(bol == true){
                    TreeNode current = qu.removeFirst();
                    if(current.left != null){
                        qu.addLast(current.left);
                    }
                    if(current.right != null){
                        qu.addLast(current.right);
                    }
                    temp.add(current.val);
                    if(i == size-1){
                        bol = false;
                    }

                }else if(bol == false){
                    TreeNode current = qu.removeLast();
                    if(current.right != null){
                        qu.addFirst(current.right);
                    }
                    if(current.left != null){
                        qu.addFirst(current.left);
                    }
                    temp.add(current.val);
                    if(i == size-1){
                        bol = true;
                    }
                }
            }
            list.add(temp);
        }
        return list;
    }
}
public class ques4 {
    public static void main(String[] args) {
        System.out.println((int)(Math.pow(2, 3)/2)%2);
    }
}
