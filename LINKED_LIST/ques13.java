// CHECK THE LINKED LIST IS PALLINDROME OR NOT.............




// METH 1..................
// package LINKED_LIST;

// public class ques13 {
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static void display(Node head){
//         while(head != null){
//             System.out.println(head.data);
//             head = head.next;
//         }
//     }

//     public static Node reverse(Node head){
//         if(head.next == null){
//             return head;
//         }

//         Node newHead = reverse(head.next);
//         head.next.next = head;
//         head.next = null;
//         return newHead;
//     }

//     public static boolean pallindrome(Node head){
//         boolean a = true;
//         Node temp1 = head;
//         Node headrev = reverse(head);
//         Node temp2 = headrev;
//         while (temp1!= null && temp2 != null) {
//             if(temp1.data != temp2.data){
//                 a = false;
//                 break;
//             }
//             temp1 = temp1.next;
//             temp2 = temp2.next;
//         }

//         return a;
//     }

//     public static void main(String[] args) {
//         Node a = new Node(10);
//         Node b = new Node(20);
//         Node c = new Node(30);
//         Node d = new Node(20);
//         Node e = new Node(10);
//         // Node f = new Node(10);
       
//         a.next = b;
//         b.next = c;
//         c.next = d;
//         d.next = e;
//         // e.next = f;

//         System.out.println(pallindrome(a));
        
//     }
// }
























// METH 2.............


public class ques13 {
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

    public static Node middle(Node head){
        Node fast = head;
        Node slow = head;
        while(fast.next != null && fast.next.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public static Node reverse(Node head){
        Node curr = head;
        Node prev = null;
        Node after = null;
        while(curr != null){
            after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }

        return prev;
    }

    public static boolean pallindrome(Node head){
        boolean c = true;
        Node x = middle(head);
        Node y = reverse(x.next);
        x.next = y;
        Node t1 = head;
        Node t2 = x.next;
        while(t1 != x.next && t2 != null){
            if(t1.data != t2.data){
                c = false;
                break;
            }
            t1 = t1.next;
            t2 = t2.next;
        }
        return c;
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(30);
        Node e = new Node(20);
        Node f = new Node(10);
       
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        System.out.println(pallindrome(a));
        
    }
}
