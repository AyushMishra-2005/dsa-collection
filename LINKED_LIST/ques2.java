// FINDING Nth NODE FROM THE END OF THE LINKED LIST(only head is given)

// package LINKED_LIST;

// public class ques2 {
//     public static class Node{
//         int data; 
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     static void display(Node temp){
//         while(temp.next != null){
//             System.out.println(temp.next);
//             temp = temp.next;
//         }
//     }

//     static int size(Node temp){
//         int count = 0;
//         while(temp != null){
//             count++;
//             temp = temp.next;
//         }
//         return count;
//     }

//     static Node nthNodeFromLast(Node head , int n){
//         int s = size(head)-n+1;
//         for(int i = 1; i<=s-1 ; i++){
//             head = head.next;
//         }
//         return head;
//     }

//     public static void main(String[] args) {
//         Node a = new Node(10);
//         Node b = new Node(20);
//         Node c = new Node(30);
//         Node d = new Node(40);
//         a.next = b;
//         b.next = c;
//         c.next = d;

//         System.out.println(nthNodeFromLast(a, 4).data);

//     }
// }











// method 2


public class ques2 {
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

    static Node nthNodeFromLast(Node head , int n){
        Node fast = head;
        Node slow = head;
        for(int i = 1; i<=n; i++){
            fast = fast.next;
        }
        while(fast != null){
            fast = fast.next;
            slow = slow.next;
        }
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

        System.out.println(nthNodeFromLast(a, 5).data);

    }
}






