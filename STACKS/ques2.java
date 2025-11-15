package STACKS;
import java.util.Stack;

public class ques2 {
    // reversing the string using iteration....
    public static void reverse(Stack<Integer> st){
        Stack<Integer> t1 = new Stack<>();
        while(st.size()>0){
            t1.push(st.pop());
        }

        Stack<Integer> t2 = new Stack<>();
        while(t1.size()>0){
            t2.push(t1.pop());
        }

        while(t2.size()>0){
            st.push(t2.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(12);
        st.push(10);
        st.push(8);
        st.push(9);
        st.push(11);

        System.out.println(st);
        reverse(st);
        System.out.println(st);

    }
}






























































































