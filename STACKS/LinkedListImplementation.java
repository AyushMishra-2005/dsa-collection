package STACKS;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
    }
}
class Stackk{
    Node head = null;
    private int size = 0;

    void push(int ele){
        Node x = new Node(ele);
        x.next = head;
        head = x;
        size++;
    }

    int pop(){
        if(size == 0){
            System.out.println("Stack is empty.");
            return -1;
        }
        int x = head.data;
        head = head.next;
        size--;
        return x;
    }

    int peek(){
        if(size == 0){
            System.out.println("Stack is empty");
            return -1;
        }
        return head.data;
    }

    int size(){
        return size;
    }

    boolean isEmpty(){
        if(size == 0){
            return true;
        }
        return false;
    }

    private void disp(Node t){
        if(t == null){
            return;
        }
        disp(t.next);
        System.out.println(t.data);
    }

    void display(){
        disp(head);
    }
}
public class LinkedListImplementation {
    public static void main(String[] args) {
        Stackk st = new Stackk();
        st.push(1);
        st.push(2);
        st.push(3); 

        System.out.println("Displaying the stack elements: ");
        st.display();

        System.out.println("Size of the Stack: ");
        System.out.println(st.size());

        System.out.println("peek of the Stack: ");
        System.out.println(st.peek());

        System.out.println("is Stack empty or not: ");
        System.out.println(st.isEmpty());




        System.out.println("deleting the peek of the stack: ");
        System.out.println(st.pop());

        System.out.println("Displaying the stack elements: ");
        st.display();

        System.out.println("Size of the Stack: ");
        System.out.println(st.size());
        

    }
}






























































































