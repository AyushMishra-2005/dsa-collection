// REMOVING Nth NODE FROM THE END OF THE LINKED LIST.......


public class ques3 {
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

    public static Node removeFromEnd(Node head,int n){
        Node slow = head;
        Node fast = head;
        for(int i = 1; i<=n; i++){
            fast = fast.next;
        }
        if(fast == null){
            head = head.next;
            return head;
        }
        while(fast.next != null){
            slow = slow.next;
            fast = fast.next;
        }
        
        slow.next = slow.next.next;
        return slow;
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

        removeFromEnd(a, 3);
        display(a);
    }
}
















































