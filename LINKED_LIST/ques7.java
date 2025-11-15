// FIND CYCLE IS PRESENT IN THE LINKED LIST OR NOT


public class ques7 {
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

    static boolean findCycleInLinkedList(Node head){
        if(head == null){
            return false;
        }
        if(head.next == null){
            return false;
        }
        Node fast = head;
        Node slow = head;
        while(fast != null){
            slow = slow.next;
            if(fast.next == null){
                return false;
            }
            fast = fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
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
        f.next = c;
        System.out.println(findCycleInLinkedList(a));
    }
}
