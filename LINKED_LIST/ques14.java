//FIND MAXIMUM TWIN SUM OF A LINKED LIST


public class ques14 {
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

    public static Node reverse(Node head){
        if(head.next == null) return head;

        Node newNode = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return newNode;
    }

    public static Node middleNode(Node head){
        Node fast = head;
        Node slow = head;
        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    public static void twinSum(Node head){
        Node t1 = head;
        Node t2 = middleNode(head);
        Node t3 = reverse(t2.next);
        t2.next = t3;
        int sum = 0;
        System.out.println("sum of the twin elements are: ");
        while(t3 != null){
            int x = t3.data + t1.data;
            System.out.println(x);
            if(x>=sum){
                sum = x;
            }
            t1 = t1.next;
            t3 = t3.next;
        }
        System.out.println("highest sum amont the twin elements are: ");
        System.out.println(sum);

    }


    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(90);
        Node c = new Node(50);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);
       
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        twinSum(a);

        
    }
}





























































