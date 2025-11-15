/* Reverse the queue */


// import java.util.Stack;
// import java.util.Queue;
// import java.util.LinkedList;
// public class ques2 {
//     public static void revese(Queue<Integer> q){
//         Stack<Integer> st = new Stack<>();
//         while(q.size() != 0){
//             st.push(q.remove());
//         }
//         while(st.size() != 0){
//             q.add(st.pop());
//         }
//         System.out.println(q);
//     }
//     public static void main(String[] args) {
//         Queue<Integer> q = new LinkedList<>();
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         q.add(4);
//         q.add(5);
//         revese(q);
//     }
// }










import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
public class ques2 {
    public static void revese(Queue<Integer> q, int k){
        Stack<Integer> st = new Stack<>();
        int j = 0;
        int n = q.size();
        while(j<k){
            st.push(q.remove());
            j++;
        }
        while(st.size() != 0){
            q.add(st.pop());
        }
        j = 0;
        while(n - k != j){
            q.add(q.remove());
            j++;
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
        System.err.println(q);
        revese(q, 3);
    }
}







































