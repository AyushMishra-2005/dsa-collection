class myQueue1<t>{
    private class Node{
        t data;
        Node next;
        public Node(t data){
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;
    
    public void add(t element){
        Node temp = new Node(element);
        if(size == 0){
            head = temp;
            tail = temp;
        }else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    public t remove(){
        if(size == 0){
            return null;
        }else{
            Node temp = head;
            head = head.next;
            size --;
            return temp.data;
        }
    }

    public t peek(){
        if(size == 0){
            return null;
        }else{
            return head.data;
        }
    }

    public int size(){
        return size;
    }

    public boolean isEmpty(){
        if(size == 0){
            return true;
        }
        return false;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
public class implementationUsingLinkedList {
    public static void main(String[] args) {
        myQueue1<Integer> obj = new myQueue1<>();
        obj.add(1);
        obj.add(2);
        obj.add(3);
        obj.add(4);
        obj.add(5);
        obj.display();


        obj.remove();
        obj.display();
    }
}
































































































