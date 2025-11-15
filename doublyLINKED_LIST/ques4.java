// FIND CRITICAL POINTS OF THE GIVEN DOUBLY LINKED LIST

package doublyLINKED_LIST;

public class ques4 {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
        }
    }

    public static void display(Node head){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void findCriticalPoint(Node head){
        Node tp = head;
        Node tc = head.next;
        Node tn = head.next.next;
        int max = 0;
        int min = 100;
        int x = 0;
        while(tn != null){
 
            if((tc.data<tp.data && tc.data<tn.data) | (tc.data>tp.data && tc.data>tn.data)){
                if(max < x) {
                    max = x;
                }
                if(min>x){
                    min = x;
                }
                x = 0;
                System.out.println(tc.data);
            }
            x++;
            tp = tp.next;
            tc = tc.next;
            tn = tn.next;
            
        }
        System.out.println("Maximum distance: "+max);
        System.out.println("Minimum distance: "+min);
    }

    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(5);
        Node d = new Node(3);
        Node e = new Node(2);
        Node f = new Node(7);
        Node g = new Node(8);
        Node h = new Node(9);
        Node i = new Node(1);
        Node j = new Node(10);


        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = i;
        i.next = j;

        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;
        f.prev = e;
        g.prev = f;
        h.prev = g;
        i.prev = h;
        j.prev = i;

        findCriticalPoint(a);
    }
}
