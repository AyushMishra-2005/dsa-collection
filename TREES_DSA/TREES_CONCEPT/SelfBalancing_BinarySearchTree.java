class AVL_Tree{
    class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int value){
            this.value = value;
        }
    }
    public AVL_Tree(){

    }

    private Node root;

    /* height of the nodes */
    private int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }


    /* inserting elements */
    public void insert(int value){
        root = insert(root, value);
    }
    private Node insert(Node node , int value){
        if(node == null){
            node = new Node(value);
            return node;
        }
        if(value < node.value){
            node.left = insert(node.left, value);
        }
        if(value > node.value){
            node.right = insert(node.right, value);
        }

        node.height = Math.max(height(node.left), height(node.right))+1;
        return rotate(node);
    }





    

    /* Self Balancing Binary Search Tree Algorithm */
    private Node rotate(Node node){
        // left heavy
        if(height(node.left) - height(node.right) > 1){
            /* case left - left */
            if(height(node.left.left) - height(node.left.right) > 0){
                return rightRotate(node);
            }

            /* case left - right */
            if(height(node.left.right) - height(node.left.left) > 0){
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        }


        // right heavy
        if(height(node.right) - height(node.left) > 1 ){
            /* case right - right */
            if(height(node.right.right) - height(node.right.left) > 0){
                return leftRotate(node);
            }

            /* case right - left */
            if(height(node.right.left) - height(node.right.right) > 0){
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
        }   

        // if both the case are not true return the original node
        return node;
    } 

    private Node rightRotate(Node node){
        Node parent = node;
        Node child = node.left;
        Node t = child.right;

        child.right = parent;
        parent.left = t;
        
        parent.height = Math.max(height(parent.left), height(parent.right)) + 1;
        child.height = Math.max(height(child.left), height(child.right)) + 1;

        return child;
    }

    private Node leftRotate(Node node){
        Node parent = node;
        Node child = node.right;
        Node t = child.left;

        child.left = parent;
        parent.right = t;

        parent.height = Math.max(height(parent.left), height(parent.right)) + 1;
        child.height = Math.max(height(child.left), height(child.right)) + 1;

        return child;
    }





   


    /* Displaying elements */
    public void display(){
        display(root , 0);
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
            System.out.println(node.value);
        }
        display(node.left, level+1);
    }


    /* checking the tree is balanced or not */
    public boolean isBalanced(){
        return isBalanced(root);
    }   
    private boolean isBalanced(Node node){
        if(node == null){
            return true;
        }

        return Math.abs(height(node.left) - height(node.right) ) <= 1 && isBalanced(node.right) && isBalanced(node.left);
    }
}
public class SelfBalancing_BinarySearchTree {
    public static void main(String[] args) {
        AVL_Tree obj = new AVL_Tree();
        obj.insert(14);
        obj.insert(17);
        obj.insert(11);
        obj.insert(7);
        obj.insert(53);
        obj.insert(4);
        obj.insert(13);
        obj.insert(12);
        obj.insert(8);
        obj.insert(60);
        obj.insert(19);
        obj.insert(16);
        obj.insert(20);

        obj.display();
    }
}








































