/* Implementation of queue using stack */

// /* method 1 */
// import java.util.Stack;
// class myQueue4{
//     Stack<Integer> st = new Stack<>();
//     Stack<Integer> temp = new Stack<>();
//     public void add(int element){
//         st.push(element);
//     }
//     public int remove(){
//         if(st.size() == 0){
//             return -1;
//         }
//         int i = 0;
//         while(i < st.size() - 1){
//             temp.push(st.pop());
//         }
//         int x = st.pop();
//         while(temp.size() != 0){
//             st.push(temp.pop());
//         }
//         return x;
//     }
//     public int peek(){
//         int i = 0;
//         for(var x : st){
//             if(i<st.size()-1){
//                 return x;
//             }
//             i++;
//         }
//         return -1;
//     }
//     public int size(){
//         return st.size();
//     }
//     public boolean isEmpty(){
//         if(st.size() == 0){
//             return true;
//         }
//         return false;
//     }
//     public void disply(){
//         for(var x : st){
//             System.out.println(x);
//         }
//     }
// }
// public class ImplementationOfQueueUsingStack {
//     public static void main(String[] args) {
//         myQueue4 obj = new myQueue4();
//         obj.add(1);
//         obj.add(2);
//         obj.add(3);
//         obj.add(4);
//         obj.add(5);
//         obj.add(6);
//         obj.remove();
//         obj.remove();
//         System.out.println(obj.peek());
//         obj.disply();
//     }
// }









/* method 2 */
import java.util.Stack;
class myQueue4{
    Stack<Integer> st = new Stack<>();
    Stack<Integer> temp = new Stack<>();
    public void add(int element){
        st.push(element);
    }
    public int remove(){
        if(st.size() == 0){
            return -1;
        }
        int i = 0;
        while(i < st.size() - 1){
            temp.push(st.pop());
        }
        int x = st.pop();
        while(temp.size() != 0){
            st.push(temp.pop());
        }
        return x;
    }
    public int peek(){
        int i = 0;
        for(var x : st){
            if(i<st.size()-1){
                return x;
            }
            i++;
        }
        return -1;
    }
    public int size(){
        return st.size();
    }
    public boolean isEmpty(){
        if(st.size() == 0){
            return true;
        }
        return false;
    }
    public void disply(){
        for(var x : st){
            System.out.println(x);
        }
    }
}
public class ImplementationOfQueueUsingStack {
    public static void main(String[] args) {
        myQueue4 obj = new myQueue4();
        obj.add(1);
        obj.add(2);
        obj.add(3);
        obj.add(4);
        obj.add(5);
        obj.add(6);
        obj.remove();
        obj.remove();
        System.out.println(obj.peek());
        obj.disply();
    }
}





































