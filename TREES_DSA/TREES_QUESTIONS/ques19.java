/* Serialize and deserialize Binary Tree--> LeetCode-297 */
package TREES_QUESTIONS;
class solution19{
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

    // public String serialize(TreeNode root) {
    //     StringBuilder pre = new StringBuilder();
    //     StringBuilder in = new StringBuilder();
    //     serializee(root, pre, in);
    //     return pre.toString() + in.toString();
    // }

    // private void serializee(TreeNode node, StringBuilder pre, StringBuilder in) {
    //     if (node == null) {
    //         return;
    //     }

    //     pre.append(node.val);
    //     serializee(node.left, pre, in);
    //     in.append(node.val);
    //     serializee(node.right, pre, in);
    // }

    // public TreeNode deserialize(String data) {
    //     String pre = data.substring(0, data.length() / 2);
    //     String in = data.substring(data.length()/2);
    //     return deserializee(pre, in);
    // }

    // private TreeNode deserializee(String pre, String in) {
    //     if (pre.isEmpty()) {
    //         return null;
    //     }

    //     char Val = pre.charAt(0);
    //     int idx = in.indexOf(Val);

    //     TreeNode root = new TreeNode((int)Val-48);

    //     String ltpre = pre.substring(1, idx+1);
    //     String rtpre = pre.substring(idx + 1);
    //     String ltin = in.substring(0, idx+1);
    //     String rtin = in.substring(idx + 1);

    //     root.left = deserializee(ltpre, ltin);
    //     root.right = deserializee(rtpre, rtin);

    //     return root;
    // }
    
    
    public String serialize(TreeNode root){
        StringBuilder st = new StringBuilder();
        serialize(st,root);
        return st.toString().trim();
    }
    private void serialize(StringBuilder st, TreeNode node){
        if(node == null){
            st.append("n ");
            return;
        }

        st.append(node.val+" ");
        serialize(st,node.left);
        serialize(st,node.right);
    }

    public TreeNode deserialize(String st){
        String[] x = st.toString().split(" ");
        return deserialize(x);
    }
    int i = 0;
    private TreeNode deserialize(String[] st){
        if(i == st.length){
            return null;
        }
        if(st[i].equals("n")){
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(""+st[i]));
        i++;
        node.left = deserialize(st);
        node.right = deserialize(st);
        return node;
    }

}
public class ques19 {
    public static void main(String[] args) {
        StringBuilder st = new StringBuilder();
        st.append(1+" ");
        st.append(2+" ");
        st.append(3+" ");
        st.append(4+" ");
        st.append(5+" ");

        String[] x = st.toString().split(" ");
        for(String l : x){
            System.out.println(l+"*");
        }
        System.out.println(st);
    }
}








































