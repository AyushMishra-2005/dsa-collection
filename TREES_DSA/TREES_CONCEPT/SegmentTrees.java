/* Making Segment Trees */

class MySegentTrees{
    private class Node{
        private int data;
        private int startInterval;
        private int endInterval;
        private Node left;
        private Node right;

        public Node(int startInterval, int endInterval){
            this.startInterval = startInterval;
            this.endInterval = endInterval;
        }
    }

    private int[] arr;
    public MySegentTrees(int[] arr){
        this.arr = arr;
        constructTree();
    }

    private Node root;

    public void constructTree(){
        root = constructTree(arr, 0, arr.length-1);
    }
    private Node constructTree(int[] arr, int st, int end){
        if(st == end){
            Node leaf = new Node(st, end);
            leaf.data = arr[st];
            return leaf;
        }

        Node node = new Node(st, end);
        node.startInterval = st;
        node.endInterval = end;

        int mid = (st + end)/2;

        node.left = constructTree(arr, st, mid);
        node.right = constructTree(arr, mid+1, end);

        node.data = node.left.data + node.right.data;
        return node;
    }


    /* Finding sum in between two given index by user */
    public int quary(int stIdx, int endIdx){
        return quary(root,stIdx, endIdx);
    }
    private int quary(Node node, int stIdx, int endIdx){
        if(node.endInterval < stIdx || node.startInterval>endIdx){
            return 0;
        }
        else if(node.startInterval>=stIdx && node.endInterval<=endIdx){
            return node.data;
        }
        else{
            return quary(node.left, stIdx, endIdx) + quary(node.right, stIdx, endIdx);
        }

    }

    /* Updating an element of the tree */
    public void update(int index, int value){
        System.out.println("Printing the element after updating the element -->>");
        update(root, index, value);
    }
    private void update(Node node, int idx, int value){
        if(node.startInterval == idx && node.endInterval == idx){
            node.data = value;
            return;
        }
        int mid = (node.startInterval + node.endInterval)/2;
        if(idx >= node.startInterval && idx <= mid){
            update(node.left, idx, value);
        }
        if(idx >= mid+1 && idx <= node.endInterval){
            update(node.right, idx, value);
        }
        node.data = node.left.data + node.right.data;
        return;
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
                System.out.print("|           ");
            }System.out.println("|---------->"+node.data+",["+node.startInterval+","+node.endInterval+"]");
        }else{
            System.out.println(root.data+",["+node.startInterval+","+node.endInterval+"]");
        }

        display(node.left, level+1);
    }
}

public class SegmentTrees {
    public static void main(String[] args) {
        int[] arr = {3,8,7,6,-2,-8,4,9};
        MySegentTrees obj = new MySegentTrees(arr);
        obj.display();
        System.out.println("The sum form index 2 to 6 is : "+obj.quary(1, 3));
        obj.update(3, 14);
        obj.display();
    }
}




























