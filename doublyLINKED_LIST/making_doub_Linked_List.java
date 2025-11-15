package doublyLINKED_LIST;

public class making_doub_Linked_List {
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

    public static void displayR(Node tail){
        Node temp = tail;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.prev;
        }
    }

    // INSERT AT AN INDEX
    public static Node insert(Node head, int val , int idx){
        Node temp = new Node(val);
        Node t = head;
        if(idx == 0){
            temp.next = head;
            head.prev = temp;
            head = temp;
        }else{
            for(int i = 0; i<idx-1; i++){
                t = t.next;
            }
            if(t.next == null){
                t.next = temp;
                temp.prev = t;
            }else{
                temp.next = t.next;
                t.next = temp;
                temp.next.prev = temp;
                temp.prev = t;
            }
        }
        return head;
    }

    // DELETE A NODE OF THE GIVEN INDEX
    public static Node delete(Node head, int idx){
        Node temp = head;
        if(idx == 0){
            head = head.next;
            head.prev = null;
        }else{
            for(int i = 0; i<idx; i++){
                temp = temp.next;
            }
            if(temp.next == null){
                temp.prev.next = null;
            }else{
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
                temp.next = null;
                temp.prev = null;
            }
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

        b.prev = a;
        c.prev = b;
        d.prev = c;
        e.prev = d;

        a=insert(a, 200, 5);
        // display(a);

        a = insert(a,300, 0);
        // display(a);

        a = insert(a, 200, 4);
        display(a);
        System.out.println("\n after deletion of node");
        a= delete(a, 7);
        display(a);
    }

}








































































