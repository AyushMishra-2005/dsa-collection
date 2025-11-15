// FINDING INTERSECTION OF TWO LINKED LISTS    

public class ques4 {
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

    static Node findIntersectionNode(Node head1 , Node head2){
        Node temp1 = head1;
        Node temp2 = head2;
        int l1 = 0;
        int l2 = 0;
        while(temp1 != null){
            l1++;
            temp1 = temp1.next;
        }
        System.out.println(l1);

        while(temp2 != null){
            l2++;
            temp2 = temp2.next;
        }
        System.out.println(l2);
        
        temp1 = head1;
        temp2 = head2;
        if(l1>l2){
            Node temp = head1;
            for(int i =0; i<l1-l2; i++){
                temp = temp.next; 
            }
            while(temp.next != temp2.next){
                temp = temp.next;
                temp2 = temp2.next;
            }
            return temp.next;
        }else if(l1<l2){
            Node temp = head2;
            for(int i =1; i<=(l2-l1); i++){
                temp = temp.next; 
            }
            while(temp.next != temp1.next){
                temp = temp.next;
                temp1 = temp1.next;
            }
            return temp.next;
        }else{
            while(temp1.next != temp2.next){
                temp1 = temp1.next;
                temp2 = temp2.next;
            }
            return temp1.next;
        }
    }


    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);


        Node f = new Node(15);
        Node g = new Node(25);
        Node h = new Node(35);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;

        f.next = g;
        g.next = h;
        h.next = c;
        System.out.println(findIntersectionNode(a,f).data);


    }
}
