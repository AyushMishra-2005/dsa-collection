package STACKS;

import java.util.Stack;

public class stacks {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        // setting the elements in the stack
        st.push(1);
        st.push(20);
        st.push(5);
        st.push(7);
        st.push(10);
        System.out.println(st);

        // finding the peek element of the stack
        System.out.println(st.peek());

        // deleting the peek element of the stack
        System.out.println(st.pop());
        System.out.println(st);

        // finding the first element of the stack
        while(st.size()>1){
            st.pop();
        }
        System.out.println("first element of the stack is "+st.peek());
    }
}






























































































