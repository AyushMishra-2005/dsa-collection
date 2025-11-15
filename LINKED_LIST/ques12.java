// REVERSING THE LINKED LIST........

// // REVERSING BY RECURSION METHOD...........

// package LINKED_LIST;

// public class ques12 {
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

//     public static void main(String[] args) {
//         Node a = new Node(10);
//         Node b = new Node(20);
//         Node c = new Node(30);
//         Node d = new Node(40);
//         Node e = new Node(50);
//         Node f = new Node(60);
       
//         a.next = b;
//         b.next = c;
//         c.next = d;
//         d.next = e;
//         e.next = f;

//         a = reverse(a);
//         display(a);
        
        
//     }
// }














// REVERSING BY ITERATIVE METHOD...........


public class ques12 {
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
        Node prev = null;
        Node agla = null;
        Node curr = head;
        while(curr != null){
            agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }

        return prev;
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

        a = reverse(a);
        display(a);
        
        
    }
}

















































