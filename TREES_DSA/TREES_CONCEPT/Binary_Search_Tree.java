class MyBST1{
    public MyBST1(){

    }

    private class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;
        Node(int value){
            this.value = value;
        }

    }

    public Node root;

    public int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height; 
    }

    public boolean isEmpty(){
        return root == null;
    }


    public void insert(int value){
        root = insert(value, root);
    }
    private Node insert(int value, Node node){
        if(node == null){
            node = new Node(value);
            return node;
        }
        if(value < node.value){
            node.left = insert(value, node.left);
        }
        if(value > node.value){
            node.right = insert(value, node.right);
        }

        node.height = Math.max(height(node.left), height(node.right))+1;
        return node;
    }



    public boolean isBalanced(){
        return isBalanced(root);
    }   
    private boolean isBalanced(Node node){
        if(node == null){
            return true;
        }

        return Math.abs(height(node.left) - height(node.right) ) <= 1 && isBalanced(node.right) && isBalanced(node.left);
    }



    public void display(){
        display(root,0);
    }
    private void display(Node node, int level){
        if(node == null){
            return;
        }
        display(node.right, level+1);

        if(level != 0){
            for(int i = 0; i<level-1; i++){
                System.out.print("|\t");
            }System.out.println("|------>"+node.value);
        }else{
            System.out.println(root.value);
        }

        display(node.left, level+1);
    }

}

public class Binary_Search_Tree {
    public static void main(String[] args) {
        MyBST1 bst = new MyBST1();
        bst.insert(15);
        bst.insert(10);
        bst.insert(16);
        bst.insert(8);
        bst.insert(9);
        bst.insert(17);
        bst.insert(12);

        System.out.println(bst.isBalanced());
        bst.display();
    }
}


































