/* Implementation of Binary Tree */

import java.util.Scanner;

class My_Binary_Tree{

    public My_Binary_Tree(){

    }

    /* Making Node class for Binary Tree */
    private static class Node{
        int value;
        Node left;
        Node right;
        public Node(int value){
            this.value = value;
        }
    }
    
    // initiation the Binary
    private Node root;

    /* Taking input for BinaryTree form the user-----> */
    public void populate(Scanner sc){

        System.out.println("Enter the value of root node: ");
        int value = sc.nextInt();
        root = new Node(value);
        populate(sc, root);

    }

    private static void populate(Scanner sc, Node node){

        /* call for inserting element of the left side of a node */
        System.out.println("Do you want to enter the left of "+ node.value);
        boolean bol = sc.nextBoolean();
        if(bol){
            System.out.println("Enter the value of the node: ");
            int value = sc.nextInt();
            node.left = new Node(value);
            populate(sc, node.left);
        }

        /* call for inserting element of the left side of a node */
        System.out.println("Do you want to enter the right of "+ node.value);
        bol = sc.nextBoolean();
        if(bol){
            System.out.println("Enter the value of the node: ");
            int value = sc.nextInt();
            node.right = new Node(value);
            populate(sc, node.right); 
        }
    }




    /* Displaying the BinaryTree----> */
    public void display(){
        display(root, "");        
    }

    private void display(Node node , String indent){
        if(node == null){
            return;
        }
        System.out.println(indent + node.value);
        display(node.left, indent+"\t\t");
        display(node.right, indent+"\t\t");
    }




    /* Another way of displaying BinaryTree----> */
    public void prettyDisplay(){
        prettyDisplay(root, 0);
    }

    private void prettyDisplay(Node node, int level){
        if(node == null){
            return;
        }

        prettyDisplay(node.right, level+1);

        if(level != 0){
            for(int i = 0; i<level-1; i++){
                System.out.print("|\t");
            }System.out.println("|------>"+node.value);
        }else{
            System.out.println(node.value);
        }

        prettyDisplay(node.left, level+1);
    }
}



public class Binary_Tree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        My_Binary_Tree bin = new My_Binary_Tree();
        bin.populate(sc); 
        bin.display();
        bin.prettyDisplay();
    }
}


































