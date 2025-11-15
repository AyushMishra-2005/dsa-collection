// FIRST NODE IS CONSIDERED AS ODD AND SECOND NODE IS CONSIDERED AS EVEN
// 1 -> 2 -> 3 -> 4 -> 5
// 1 -> 2 -> 3 -> 4 -> 5



public class ques15 {
    public static class Node{
        int data;
        Node next;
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

    public static void seperate(Node head){
        int i = 1;
        Node odd = new Node(1);
        Node even = new Node(2);
        Node temp = head;
        Node temp1 = odd;
        Node temp2 = even;
        while(temp != null){
            if(i%2 == 0){
                temp2.next = temp;
                temp2 = temp;
            }else{
                temp1.next = temp;
                temp1 = temp;
            }
            temp = temp.next;
            i++;
        }
        odd = odd.next;
        even = even.next;
        if(temp1.next == null){
            temp1.next = even;
            temp2.next = null;
        }
        if(temp2.next == null){
            temp1.next = even;
        }
        display(odd);
        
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
        seperate(a);
        
    }
}






































































