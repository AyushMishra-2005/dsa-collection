class MyBST{
    MyBST(){

    }

    class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;

        Node(int value){
            this.value = value;
        }
    }

    private Node root;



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

        node.height = Math.abs(height(node.right) - height(node.left)) + 1;

        return node;
    }


    

    public void display(){
        display(root, 0);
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





    public void getMiddle(int[] arr){
        getMiddle(arr, 0, arr.length-1);
    }
    private void getMiddle(int[] arr, int st, int end){
        if(st >= end){
            return;
        }

        int mid = (st+end)/2;
        insert(arr[mid]);

        getMiddle(arr, st, mid);
        getMiddle(arr, mid+1, end);
    }
}



public class BST_On_SortedArray {
    public static void main(String[] args) {
        MyBST bstt = new MyBST();
        

        int[] arr = {10,20,30,40,50,60,70,80};
        bstt.getMiddle(arr);
        bstt.display();
    }    
}














































