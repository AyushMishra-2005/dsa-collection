// package practice;
// import java.util.*;
// public class p1{
//     private static class Node{
//         int value;
//         Node left;
//         Node right;
//         public Node(int value){
//             this.value = value;
//         }
//     }

//     private Node root;

//     public void populate(Scanner sc){
//         System.out.println("Enter root node: ");
//         root = new Node(sc.nextInt());
//         populate(sc, root);
//     }
//     public void populate(Scanner sc , Node node){
//         System.out.println("Do you want to enter the left of "+node.value);
//         boolean bol = sc.nextBoolean();
//         if(bol){
//             System.out.println("Enter the value of the node: ");
//             node.left = new Node(sc.nextInt());
//             populate(sc , node.left);
//         }

//         System.out.println("Do you want to enter the right side of "+node.value);
//         bol = sc.nextBoolean();
//         if(bol){
//             System.out.println("Enter the value of the node: ");
//             node.right = new Node(sc.nextInt());
//             populate(sc, node.right);
//         }
//     }


//     public void display(){
//         display(root, "");
//     }
//     private void display(Node node, String indent){
//         if(node == null){
//             return;
//         }

//         System.out.println(indent + node.value);
//         display(node.left, indent+"\t\t");
//         display(node.right, indent+"\t\t");
//     }



//     public static void main(String[] args) {
        
//     }
// }



package practice;
public class p1{
    class Node{
        int value;
        Node left;
        Node right;
        int height;
        public Node(int value){
            this.value = value;
        }
    }

    private Node root;

    private int height(Node node){
        if(node == null){
            return -1;
        }
        return node.height;
    }


    public void insert(int value){
        root = insert(root, value);
    }
    private Node insert(Node node, int value){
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

        node.height = Math.max(height(node.left), height(node.right)) + 1;

        return rotate(node);

    }


    private Node rotate(Node node){
        if(height(node.left) - height(node.right) > 1){
            if(height(node.left.left) - height(node.left.right) > 0){
                return rightRotate(node);
            }

            if(height(node.left.right) - height(node.left.left) > 0){
                node.left = leftRotate(node.left);
                return rightRotate(node);
            }
        }

        if(height(node.right) - height(node.left) > 1){
            if(height(node.right.right) - height(node.right.left) > 0){
                return leftRotate(node);
            }
            if(height(node.right.left) - height(node.right.right) > 0){
                node.right = rightRotate(node.right);
                return leftRotate(node);
            }
        }

        return node;
    }

    private Node leftRotate(Node node){
        Node parent = node;
        Node child = node.left;
        Node t = child.right;

        child.right = parent;
        parent.left = t;

        parent.height = Math.max(height(parent.left), height(parent.right)) + 1;
        child.height = Math.max(height(child.left) , height(child.right)) + 1;

        return node;

    }
    private Node rightRotate(Node node){
        Node parent = node;
        Node child = node.right;
        Node t = child.right;

        child.left = parent;
        parent.right = t;

        parent.height = Math.max(height(parent.left), height(parent.right)) + 1;
        child.height = Math.max(height(child.left) , height(child.right)) + 1;

        return node;
    }




    public static void main(String[] args) {
        
    }
}










































