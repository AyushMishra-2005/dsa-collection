package doublyLINKED_LIST;

public class ques2 {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static boolean checkPallindrome(Node head){
        boolean cond = true;
        Node t1 = head;
        while(t1.next != null){
            t1 = t1.next;
        }
        Node t2 = head; 
        while(t2 != t1 && t2.prev != t1){
            if(t1.data != t2.data){
                cond = false;
                break;
            }
            t2 = t2.next;
            t1 = t1.prev;
        }
        return cond;
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(60);
        Node d = new Node(60);
        Node e = new Node(20);
        Node f = new Node(10);


        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;
        f.prev = e;
        System.out.println(checkPallindrome(a));
    }
}
