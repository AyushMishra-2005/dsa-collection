// GIVEN A LINKED LIST, SPLIT IT INTO TWO LINKED LIST SUCH THAT, ONE CONTAINS EVEN VALUES,
// AND OTHER CONTAINS THE ODD VALUES......


public class ques10 {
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

    public static void splitIntoEvenAndOdd(Node head){
        Node temp = head;
        Node even = new Node(100);
        Node temp1 = even;
        Node odd = new Node(99);
        Node temp2 = odd;
        while(temp != null){
            if(temp.data % 2 == 0){
                temp1.next = temp;
                temp1 = temp1.next;
            }else if(temp.data % 2 != 0){
                temp2.next = temp;
                temp2 = temp2.next;
            }
            temp = temp.next;
            
        }
        temp1.next = null;
        temp2.next = null;
        even = even.next;
        odd = odd.next;
        System.out.println("Linked list containing even numbers is: ");
        display(even);
        System.out.println("Linked list containing odd numbers is: ");
        display(odd);
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(22);
        Node c = new Node(35);
        Node d = new Node(23);
        Node e = new Node(43);
        Node f = new Node(76);
        Node g = new Node(12);
        Node h = new Node(33);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;

        splitIntoEvenAndOdd(a);
    }
}
