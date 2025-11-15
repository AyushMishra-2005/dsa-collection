// package doublyLINKED_LIST;

// public class ques5 {
//     public static class Node{
//         int data;
//         Node next;
//         Node prev;
//         Node child;
//         Node(int data){
//             this.data = data;
//         }
//     }

//     public static void display(Node head){
//         Node temp = head;
//         while(temp != null){
//             System.out.println(temp.data);
//             temp = temp.next;
//         }
//     }

//     public static Node make(Node head){
//         Node temp = head;
//         while(temp != null){
//             if(temp.child != null){
//                 Node tempNext = temp.next;
//                 Node childHead = make(temp.child);
//                 temp.next = childHead;
//                 childHead.prev = temp;
//                 while(childHead.next != null){
//                     childHead = childHead.next;
//                 }
//                 childHead.next = tempNext;
//                 tempNext.prev = childHead;
//                 temp = tempNext;
//             }
//             else{
//                 temp = temp.next;
//             }
//         }
//     }

//     public static void main(String[] args) {
//         Node a = new Node(1);
//         Node b = new Node(2);
//         Node c = new Node(3);
//         Node d = new Node(4);
//         Node e = new Node(5);
//         Node f = new Node(6);
//         a.next = b;
//         b.next = c;
//         c.next = d;
//         d.next = e;
//         e.next = f;

//         b.prev = a;
//         c.prev = b;
//         d.prev = c;
//         e.prev = d;
//         f.prev = e;



//         Node g = new Node(7);
//         Node h = new Node(8);
//         Node i = new Node(9);
//         Node j = new Node(10);
//         g.next = h;
//         h.next = i;
//         i.next = j;

//         h.prev = g;
//         i.prev = h;
//         j.prev = i;


//         Node k = new Node(11);
//         Node l = new Node(12);
//         k.next = l;
//         l.prev = k;


//         // Making child connections
//         c.child = g;
//         h.child = k;



        

//     }
// }
