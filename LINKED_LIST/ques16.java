// COPY LIST WITH RANDOM POINTERS..................

public class ques16 {
    public static class Node{
        int data;
        Node next;
        Node random;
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

    public static void displayRandom(Node head){
        Node temp = head;
        System.out.println("Node data"+" ---> "+"Random value");
        while(temp != null){
            if(temp.random == null){
                System.out.println(temp.data+" ---> "+temp.random);
                temp = temp.next;
                continue;
            }
            System.out.println(temp.data+" ---> "+temp.random.data);
            temp = temp.next;
        }
    }

    public static Node deepCopy(Node head){
        Node temp = head;
        Node headCopy = new Node(0);
        Node temp1 = headCopy;
        while(temp != null){
            Node x = new Node(temp.data);
            temp1.next = x;
            temp1 = temp1.next;
            temp = temp.next;
        }
        headCopy = headCopy.next;
        return headCopy;
    }

    public static Node copyRandomPointers(Node head){
        Node head1 = head;
        // creating deep copy from the provided head
        Node head2 = deepCopy(head1);
        Node head3 = new Node(0);
        Node temp = head3;
        Node t1 = head1;
        Node t2 = head2;


        // alternating connections 
        while(t2 != null){
            temp.next = t1;
            temp = t1;
            t1 = t1.next;

            temp.next = t2;
            temp = t2;
            t2 = t2.next;
        }
        temp = head3;
        t1 = head1;
        t2 = head2;


        //assigning random pointers
        while(t1 != null){
            if(t1.random == null){
                t2.random = null;
            }else{
                t2.random = t1.random.next;
            }
            t1 = t2.next;
            if(t1 != null) t2 = t1.next;
        }
        t1 = head1;
        t2 = head2;


        // separating connections
        while(t1 != null){
            t1.next = t2.next;
            t1 = t1.next;
            if(t1 == null) break;

            t2.next = t1.next;
            if(t2.next == null) break;
            t2 = t2.next;
        }
        
        return head2;

    }

    public static void main(String[] args) {
        Node a = new Node(7);
        Node b = new Node(13);
        Node c = new Node(11);
        Node d = new Node(10);
        Node e = new Node(1);
        
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        a.random = null;
        b.random = a;
        c.random = e;
        d.random = c;
        e.random = a;


        System.out.println("Original linked list>>>>>>>");
        displayRandom(copyRandomPointers(a));

        System.out.println("\nCopied from original linked list>>>>>>>");
        displayRandom(copyRandomPointers(a));

    }
}

























