// DELETING A ELEMENT FROM LINKED LIST WHEN THE NODE IS GIVEN




public class ques1 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
    static void deleteNode(Node tar){
        tar.data = tar.next.data;
        tar.next = tar.next.next;
    }
    static void display(Node temp){
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        display(a);
        deleteNode(c);
        display(a);

    }
}




























































































