// Implementation of the Stack using Arrays....

package STACKS;

class Stack{
    private int idx = 0; 
    private int[] arr = new int[5];

    void push(int x){
        if(isFull()){
            System.out.println("your stack is full");
            return;
        }
        arr[idx] = x;
        idx++;
    }

    int peek(){
        if(idx == 0){
            System.out.println("Stack is empty.");
            return -1;
        }
        return arr[idx-1];
    }

    int pop(){
        if(idx == 0){
            System.out.println("Stack is empty");
            return -1;
        }
        int y = arr[idx-1];
        arr[idx-1] = 0;
        idx--;
        return y;
    }

    int size(){
        return idx;
    }

    void display(){
        for(int i = 0; i<idx; i++){
            System.out.println(arr[i]);
        }
    }

    boolean isEmpty(){
        if(idx == 0){
            return true;
        }
        return false;
    }

    boolean isFull(){
        if(idx == arr.length){
            return true;
        }
        return false;
    }

    int capacity(){
        return arr.length;
    }
}

public class ArrayImplementation {
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
        st.display();
        System.out.println("capacity of the Stack is: ");
        System.out.println(st.capacity());
        System.out.println("Size of the stack is: ");
        System.out.println(st.size());
    }
}































































































