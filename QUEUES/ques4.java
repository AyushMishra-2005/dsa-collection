/* Reorder queue ( Interleave 1st half with 2nd half ) */
import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;
public class ques4 {
    public static void reorder(Queue<Integer> q){
        Stack<Integer> st = new Stack<>();
        int size = q.size();
        for(int i = 0; i<size/2; i++){
            st.add(q.remove());
        }
        while(st.size() != 0){
            q.add(st.pop());
        }
        for(int i = 0; i<size/2; i++){
            st.add(q.remove());
        }
        for(int i = 0; i<size/2; i++){
            int x = st.pop();
            int y = q.remove();
            q.add(x);
            q.add(y);
        }
        for(int i = 0; i<size; i++){
            st.push(q.remove());
        }
        for(int i = 0; i<size; i++){
            q.add(st.pop());
        }
        System.out.println(q);

    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        reorder(q);
    }
}




























































