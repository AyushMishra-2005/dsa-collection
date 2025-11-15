class MyBST2{
    public MyBST2(){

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



    /* Displaying the tree Stracture: */
    public void display(){
        System.out.println("Displaying the tree: ");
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




    /* Displaying PreOrder Traversal: */
    public void DisplayByPre_OrderTraversal(){
        System.out.println("Displaying PreOrder Traversal: ");
        DisplayByPre_OrderTraversal(root);
    }
    private void DisplayByPre_OrderTraversal(Node node){
        if(node == null){
            return;
        }

        System.out.print(node.value+" ");
        DisplayByPre_OrderTraversal(node.left);
        DisplayByPre_OrderTraversal(node.right);
    }




    /* Displaying InOrder Traversal: */
    public void DisplayByIn_OrderTraversal(){
        System.out.println("\nDisplaying InOrder Traversal: ");
        DisplayByIn_OrderTraversal(root);
    }
    private void DisplayByIn_OrderTraversal(Node node){
        if(node == null){
            return;
        }

        DisplayByIn_OrderTraversal(node.left);

        System.out.print(node.value+" ");

        DisplayByIn_OrderTraversal(node.right);
    }



    /* Displaying PostOrder Traversal: */
    public void DisplayByPost_OrderTraversal(){
        System.out.println("\nDisplaying PostOrder Traversal: ");
        DisplayByPost_OrderTraversal(root);
    }
    private void DisplayByPost_OrderTraversal(Node node){
        if(node == null){
            return;
        }

        DisplayByPost_OrderTraversal(node.left);
        DisplayByPost_OrderTraversal(node.right);
        System.out.print(node.value+" ");
    }
}

public class PreOrderTraversal {
    public static void main(String[] args) {
        MyBST2 bst = new MyBST2();
        bst.insert(15);
        bst.insert(10);
        bst.insert(16);
        bst.insert(8);
        bst.insert(9);
        bst.insert(17);
        bst.insert(12);
        
        bst.display();
        bst.DisplayByPre_OrderTraversal();
        bst.DisplayByIn_OrderTraversal();
        bst.DisplayByPost_OrderTraversal();
    }
}












































