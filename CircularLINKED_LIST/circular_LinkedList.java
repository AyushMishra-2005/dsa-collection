package CircularLINKED_LIST;

public class circular_LinkedList {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    // DISPLAYING A CIRCULAR LINKED LIST
    public static void display(Node head){
        Node temp = head.next;
        System.out.println(head.data);
        while(temp != head){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    // DELETING HEAD FROM THE LINKED LIST
    public static Node deletingHead(Node head){
        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = head.next;
        head = head.next;
        return head;
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = a;

        a = deletingHead(a);
        display(a);
        
    }
}


















































