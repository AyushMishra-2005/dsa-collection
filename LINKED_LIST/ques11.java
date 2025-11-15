// REMOVE DUPLICATE ELEMENTS FROM A LINKED LIST 

public class ques11 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        while(head != null){
            System.out.println(head.data);
            head = head.next;
        }
    }

    public static void removeDuplicateElements(Node head){
        Node fast = head;
        Node slow = head;
        while(fast!= null){
            while(fast.next != null && fast.data == fast.next.data){
                fast = fast.next;
            }
            fast = fast.next;
            slow.next = fast;
            slow = fast;
        }
        display(head);
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(10);
        Node c = new Node(10);
        Node d = new Node(23);
        Node e = new Node(43);
        Node f = new Node(43);
        Node g = new Node(12);
        Node h = new Node(12);
        Node i = new Node(10);


        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = i;
        removeDuplicateElements(a);

    }
}












































































