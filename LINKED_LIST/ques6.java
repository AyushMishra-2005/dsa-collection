// DELETING MIDDLE ELEMENT OF A LINKED LIST 

public class ques6 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    static void display(Node temp){
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    static Node MiddleElement(Node head){
        Node fast = head;
        Node slow = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    static void deleteMiddleElement(Node head){
        Node mid = MiddleElement(head);
        mid.data = mid.next.data;
        mid.next = mid.next.next;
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

        System.out.println("Linked list before deleting the middle Node......");
        display(a);

        System.out.println("Linked list after deleting the middle Node......");
        deleteMiddleElement(a);
        display(a);
    }
}



























































