// package LINKED_LIST;

// public class LinkedList{
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static void main(String[] args) {
//         Node A = new Node(3);
//         Node B = new Node(5);
//         Node C = new Node(8);
//         Node D = new Node(10);
//         Node E = new Node(16);
//         System.out.println(A.data);
//         System.out.println(B.data);
//         System.out.println(A);
//         System.out.println(A.next);
//         System.out.println(B);
//         A.next = B;
//         System.out.println(A.next.data);
//     }
// }










// // DISPLAYING A LINKED LIST......................

// package LINKED_LIST;

// public class LinkedList{
//     public static class Node{
//         int data;     // value
//         Node next;    // address of the next node
//         Node(int data){
//             this.data = data;
//         }
//     }

//     static void displayLinkedList(Node head){
//         System.out.println("\nDisplaying Linked List through a method.");
//         Node temp = head;
//         while(temp != null){
//             System.out.print(temp.data+" ");
//             temp = temp.next;
//         }
//     }

//     public static void main(String[] args) {
//         Node A = new Node(3);
//         Node B = new Node(5);
//         Node C = new Node(8);
//         Node D = new Node(10);
//         Node E = new Node(16);
//         A.next = B;
//         B.next = C;
//         C.next = D;
//         D.next = E;
//         // System.out.println(A.data);
//         // System.out.println(A.next.data);
//         // System.out.println(A.next.next.data);
//         // System.out.println(A.next.next.next.data);
//         // System.out.println(A.next.next.next.next.data);

//         Node temp = A;
//         for(int i = 0; i<5; i++){
//             System.out.print(temp.data+" ");
//             temp = temp.next;
//         }
        
//         System.out.println("\nAnother meth to display Linked list when only head is given: ");

//         Node tempp = A;
//         while(tempp != null){
//             System.out.print(tempp.data+" ");
//             tempp = tempp.next;
//         }

//         displayLinkedList(A);

//     }
// }






// // PRINTING THE LINKED LIST RECURSIVELY...........

// package LINKED_LIST;
// public class LinkedList{
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static void printLinkedList(Node Head){
//         if(Head == null){
//             return;
//         }
//         System.out.print(Head.data+" ");
//         printLinkedList(Head.next);
//     }

//     public static void main(String[] args) {
//         Node a = new Node(10);
//         Node b = new Node(20);
//         Node c = new Node(30);
//         Node d = new Node(40);
//         Node e = new Node(50);
//         a.next = b;
//         b.next = c;
//         c.next = d;
//         d.next = e;
//         printLinkedList(a);

//     }
// }






// // FINDING THE LENGTH OF THE LINKED LIST

// package LINKED_LIST;
// public class LinkedList{
//     public static class Node{
//         int data;
//         Node next;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static void printLinkedList(Node Head){
//         if(Head == null){
//             return;
//         }
//         System.out.print(Head.data+" ");
//         printLinkedList(Head.next);
//     }

//     public static int findLength(Node head){
//         if(head == null){
//             return 0;
//         }
//         return 1+findLength(head.next);
//     }

//     public static void main(String[] args) {
//         Node a = new Node(10);
//         Node b = new Node(20);
//         Node c = new Node(30);
//         Node d = new Node(40);
//         Node e = new Node(50);
//         a.next = b;
//         b.next = c;
//         c.next = d;
//         d.next = e;
//         System.out.println("Given linked list is: ");
//         printLinkedList(a);

//         Node temp = a;
//         int len = 0;
//         while(temp != null){
//             len++;
//             temp = temp.next;
//         }
//         System.out.println("\nLength: "+len);

//         System.out.println(findLength(a));

//     }
// }









































