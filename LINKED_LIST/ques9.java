// MERGING TWO SORTED LINKED LIST









// // USING EXTRA SPACE.........

// package LINKED_LIST;

// public class ques9 {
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

//     public static Node merge(Node head1 , Node head2){
//         Node temp = new Node(100);
//         Node head = temp;
//         Node temp1 = head1;
//         Node temp2 = head2;
//         while(temp1 != null && temp2 != null){
//             if(temp1.data>temp2.data){
//                 temp.next = temp2;
//                 temp2 = temp2.next;
//                 temp = temp.next;
//             }else{
//                 temp.next = temp1;
//                 temp1 = temp1.next;
//                 temp = temp.next;
//             }
//         }
//         if(temp1 != null){
//             temp.next = temp1;
//         }
//         if(temp2 != null){
//             temp.next = temp2;
//         }
//         head = head.next;
//         return head;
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

//         Node A = new Node(5);
//         Node B = new Node(15);
//         Node C = new Node(35);
//         Node D = new Node(35);
//         Node E = new Node(55);
//         A.next = B;
//         B.next = C;
//         C.next = D;
//         D.next = E;

//         display(merge(a, A));

        
//     }
// }












// WITHOUT USING EXTREA SPACE........


public class ques9 {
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

    public static Node merge(Node head1 , Node head2){
        Node head = new Node(100);
        Node temp = head;
        Node temp1 = head1;
        Node temp2 = head2;
        while(temp1 != null & temp2 != null){
            if(temp1.data > temp2.data){
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }else{
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            }
        }
        head = head.next;
        if(temp1 != null){
            temp.next = temp1;
        }
        if(temp2 != null){
            temp.next = temp2;
        }
        return head;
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

        Node A = new Node(5);
        Node B = new Node(15);
        Node C = new Node(35);
        Node D = new Node(35);
        Node E = new Node(55);
        A.next = B;
        B.next = C;
        C.next = D;
        D.next = E;
        display(merge(a, A));
        
    }
}

























































