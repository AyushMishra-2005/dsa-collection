/* Convert sorted array to binary search tree--> Leet Code-108 */

package TREES_QUESTIONS;
class solution13{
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
    TreeNode root;
    public TreeNode getSolution(int[] arr, int st, int end){
        if(st > end){
            return null;
        }

        int mid = (st + end) / 2;
        TreeNode node = new TreeNode(arr[mid]);
        
        node.left = getSolution( arr, st, mid-1);
        node.right = getSolution( arr, mid+1, end);
        return node;

    }
    public TreeNode sortedArrayToBST(int[] nums) {
        root = getSolution(nums, 0, nums.length - 1);
        return root;
    }
}
public class ques13 {
    public static void main(String[] args) {
        
    }
}









































