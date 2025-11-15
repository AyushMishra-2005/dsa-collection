// FIND THE NODE WHERE THE CYCLE BEGINS


public class ques8 {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }

    static Node findNodeOfTheCycle(Node head){
        Node fast = head;
        Node slow = head;
        while(fast != null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                break;
            }
        }
        Node temp = head;
        while(temp.next != slow.next){
            temp = temp.next;
            slow = slow.next;
        }
        return temp.next;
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
        f.next = d;

        System.out.println(findNodeOfTheCycle(a).data);
    }
}
