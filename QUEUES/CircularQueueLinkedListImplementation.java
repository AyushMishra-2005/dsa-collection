class myQueue3<t>{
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
            temp.next = head;
            tail = tail.next;
        }
        size++;
    }

    public t remove(){
        if(size == 0){
            return null;
        }
        else if(head == tail){
            Node temp = head;
            head = head.next;
            tail = tail.next;
            size --;
            return temp.data;
        }
        else{
            Node temp = head;
            head = head.next;
            tail.next = head;
            size--;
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
        while(temp != tail){
            System.out.println(temp.data);
            temp = temp.next;
        }
        if(size != 0){
            System.out.println(temp.data);
        }
    }
}
public class CircularQueueLinkedListImplementation {
    public static void main(String[] args) {
        myQueue3<String> q = new myQueue3<>();
        q.add("a");
        q.add("b");
        q.add("c");
        q.add("d");

        q.remove();
        q.add("e");
        // q.remove();
        // q.remove();
        // q.remove();
        // q.remove();
        q.add("Ayush");
        q.display();
    }
}



















































