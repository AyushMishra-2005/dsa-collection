// TWO SUM IN A DOUBLY LINKED LIST

package doublyLINKED_LIST;

public class ques3 {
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

    public static void twoSum(Node head, int target){
        Node h = head;
        Node t = head;
        while(t.next != null){
            t = t.next;
        }
        while(t.data > h.data){
            if(t.data+h.data == target){
                System.out.println(h.data);
                System.out.println(t.data);
                break;
            }
            else if(h.data+t.data > target){
                t = t.prev;
            }
            else if(h.data+t.data<target){
                h = h.next;
            }
        }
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

        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;
        f.prev = e;
        twoSum(a, 110);
    }
}













































































